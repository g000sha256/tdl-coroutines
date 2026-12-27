cmake_minimum_required(VERSION 3.16...3.31)

project(TdJvm LANGUAGES C CXX)

if (NOT TD_API_JAVA_PACKAGE)
    message(FATAL_ERROR "TD_API_JAVA_PACKAGE is required")
endif ()

find_package(JNI REQUIRED)
get_filename_component(TD_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../../../td" ABSOLUTE)

set(BUILD_TESTING OFF CACHE BOOL "")
set(CCACHE_FOUND OFF CACHE BOOL "")
set(TD_ENABLE_PCH ON CACHE BOOL "")
# The JSON bridge needs no generated Java API or JVM import library.
set(TD_ENABLE_JNI OFF CACHE BOOL "")

if (MSVC)
    # TDLib splits tdcore into two libraries for MSVC whole-program optimization.
    set(TD_ENABLE_LTO ON CACHE BOOL "")
    set(TD_ENABLE_MULTI_PROCESSOR_COMPILATION ON CACHE BOOL "")
    set(release_flags "/O1 /Gw /DNDEBUG")
elseif (APPLE)
    set(release_flags "-Oz -DNDEBUG -flto=thin")
else ()
    set(release_flags "-Oz -DNDEBUG -flto=full -fno-asynchronous-unwind-tables -fno-unwind-tables")
    set(CMAKE_EXE_LINKER_FLAGS "${CMAKE_EXE_LINKER_FLAGS} -fuse-ld=lld")
endif ()
set(CMAKE_C_FLAGS_RELEASE "${release_flags}")
set(CMAKE_CXX_FLAGS_RELEASE "${release_flags}")

add_subdirectory("${TD_DIR}" td EXCLUDE_FROM_ALL)

set(CMAKE_MODULE_PATH "${TD_DIR}/CMake")
include(TdSetUpCompiler)
td_set_up_compiler()

add_library(tdjni SHARED
        "${TD_DIR}/example/java/td_jni.cpp"
        "${TD_DIR}/td/tl/tl_jni_object.cpp"
)
target_include_directories(tdjni SYSTEM PRIVATE ${JNI_INCLUDE_DIRS})
target_compile_definitions(tdjni PRIVATE TD_JSON_JAVA=1 PACKAGE_NAME="${TD_API_JAVA_PACKAGE}")
target_link_libraries(tdjni PRIVATE Td::TdJsonStatic tdutils)
set_target_properties(tdjni PROPERTIES OUTPUT_NAME tdjsonjava)

if (MSVC)
    set_target_properties(tdjni PROPERTIES RUNTIME_OUTPUT_DIRECTORY_RELEASE "${CMAKE_CURRENT_BINARY_DIR}")
    target_compile_definitions(tdjni PRIVATE _DISABLE_CONSTEXPR_MUTEX_CONSTRUCTOR)
    target_compile_options(tdjni PRIVATE /GL)
    target_link_options(tdjni PRIVATE /Brepro /LTCG /OPT:REF /OPT:ICF /INCREMENTAL:NO)
elseif (APPLE)
    target_link_options(tdjni PRIVATE "LINKER:-exported_symbol,_JNI_OnLoad")
else ()
    include(ProcessorCount)
    ProcessorCount(jobs)
    if (jobs GREATER 0)
        target_link_options(tdjni PRIVATE "LINKER:--lto-partitions=${jobs}")
    endif ()
    target_link_options(tdjni PRIVATE
            -fuse-ld=lld -static-libstdc++ -static-libgcc
            "LINKER:--version-script=${CMAKE_CURRENT_SOURCE_DIR}/jni.map"
            "LINKER:--icf=all,--strip-all,-O2,-z,defs,-z,noexecstack,-z,relro,-z,now"
    )
    set_property(TARGET tdjni APPEND PROPERTY LINK_DEPENDS "${CMAKE_CURRENT_SOURCE_DIR}/jni.map")
endif ()
