cmake_minimum_required(VERSION 3.13)

project(TdAndroid LANGUAGES C CXX)

get_filename_component(TD_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../../../td" ABSOLUTE)
set(CMAKE_MODULE_PATH "${TD_DIR}/CMake")
include(TdSetUpCompiler)
td_set_up_compiler()
set(CMAKE_C_FLAGS_RELEASE "-Oz -DNDEBUG -g0 -flto=full")
set(CMAKE_CXX_FLAGS_RELEASE "${CMAKE_C_FLAGS_RELEASE}")

include(../td-dependencies.cmake)
add_subdirectory("${TD_DIR}" td EXCLUDE_FROM_ALL)
set(jni_sources "${TD_DIR}/example/java/td_jni.cpp")
include(../prelink-jni.cmake)
