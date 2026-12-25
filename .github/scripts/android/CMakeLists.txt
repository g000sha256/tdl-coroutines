cmake_minimum_required(VERSION 3.13)

project(TdAndroid LANGUAGES CXX)

get_filename_component(TD_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../../../td" ABSOLUTE)
set(CMAKE_MODULE_PATH "${TD_DIR}/CMake")
include(TdSetUpCompiler)
td_set_up_compiler()
string(APPEND CMAKE_CXX_FLAGS_RELWITHDEBINFO " -flto -Oz")

set(OPENSSL_USE_STATIC_LIBS ON)
find_package(OpenSSL CONFIG REQUIRED PATHS "${DEPS_DIR}" NO_DEFAULT_PATH NO_CMAKE_FIND_ROOT_PATH)
find_package(ZLIB CONFIG REQUIRED COMPONENTS static PATHS "${DEPS_DIR}" NO_DEFAULT_PATH NO_CMAKE_FIND_ROOT_PATH)
message(STATUS "Using OpenSSL ${OpenSSL_VERSION} and zlib ${ZLIB_VERSION} for ${ANDROID_ABI}")

# TDLib expects the variables normally provided by FindZLIB.
get_target_property(ZLIB_INCLUDE_DIR ZLIB::ZLIBSTATIC INTERFACE_INCLUDE_DIRECTORIES)
set(ZLIB_LIBRARIES ZLIB::ZLIBSTATIC)
add_subdirectory("${TD_DIR}" td)

add_library(tdjni SHARED "${TD_DIR}/example/java/td_jni.cpp")
target_link_libraries(tdjni PRIVATE Td::TdJsonStatic)
target_compile_definitions(tdjni PRIVATE TD_JSON_JAVA=1 PACKAGE_NAME="${TD_API_JAVA_PACKAGE}")
target_link_options(tdjni PRIVATE "LINKER:--thinlto-jobs=all")
set_target_properties(tdjni PROPERTIES OUTPUT_NAME tdjsonjava)
