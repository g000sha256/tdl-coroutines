cmake_minimum_required(VERSION 3.16...3.31)

project(TdJvm LANGUAGES C CXX)

if (NOT TD_API_JAVA_PACKAGE)
    message(FATAL_ERROR "TD_API_JAVA_PACKAGE is required")
endif ()

if (MINGW)
    file(TO_CMAKE_PATH "$ENV{JAVA_HOME}/include" jdk_include)
    set(JNI_INCLUDE_DIRS "${jdk_include}" "${jdk_include}/win32")
else ()
    find_package(JNI REQUIRED)
    if (APPLE)
        set(release_flags "-Oz -DNDEBUG -flto=thin")
    else ()
        set(release_flags "-Oz -DNDEBUG -flto=full -fno-asynchronous-unwind-tables -fno-unwind-tables")
        set(CMAKE_EXE_LINKER_FLAGS "${CMAKE_EXE_LINKER_FLAGS} -fuse-ld=lld")
    endif ()
    set(CMAKE_C_FLAGS_RELEASE "${release_flags}")
    set(CMAKE_CXX_FLAGS_RELEASE "${release_flags}")
endif ()
get_filename_component(TD_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../../../td" ABSOLUTE)

set(BUILD_TESTING OFF CACHE BOOL "")
set(CCACHE_FOUND OFF CACHE BOOL "")
set(TD_ENABLE_PCH ON CACHE BOOL "")
# The JSON bridge needs no generated Java API or JVM import library.
set(TD_ENABLE_JNI OFF CACHE BOOL "")

include(../td-dependencies.cmake)
add_subdirectory("${TD_DIR}" td EXCLUDE_FROM_ALL)

set(CMAKE_MODULE_PATH "${TD_DIR}/CMake")
include(TdSetUpCompiler)
td_set_up_compiler()

set(jni_sources
        "${TD_DIR}/example/java/td_jni.cpp"
        "${TD_DIR}/td/tl/tl_jni_object.cpp"
)
if (MINGW OR APPLE)
    add_library(tdjni SHARED ${jni_sources})
    target_include_directories(tdjni SYSTEM PRIVATE ${JNI_INCLUDE_DIRS})
    target_compile_definitions(tdjni PRIVATE TD_JSON_JAVA=1 PACKAGE_NAME="${TD_API_JAVA_PACKAGE}")
    target_link_libraries(tdjni PRIVATE Td::TdJsonStatic tdutils)
    set_target_properties(tdjni PROPERTIES OUTPUT_NAME tdjsonjava)

    if (MINGW)
        # LLD's MinGW driver does not support TDLib's --exclude-libs flag.
        string(REPLACE "-Wl,--exclude-libs,ALL" "" CMAKE_SHARED_LINKER_FLAGS "${CMAKE_SHARED_LINKER_FLAGS}")
        set_target_properties(tdjni PROPERTIES PREFIX "")
        target_link_libraries(tdjni PRIVATE bcrypt winpthread)
        target_link_options(tdjni PRIVATE -static -fuse-ld=lld
                "LINKER:--exclude-all-symbols,--gc-sections,--icf=all,--no-insert-timestamp,-s"
                "LINKER:-Xlink=-mllvm:-enable-merge-functions")
    else ()
        target_link_options(tdjni PRIVATE "LINKER:-exported_symbol,_JNI_OnLoad")
    endif ()
else ()
    include(../prelink-jni.cmake)
endif ()
