#!/usr/bin/env bash

set -euo pipefail

read -r -a cmake_args <<< "$TDL_CMAKE_ARGS"

build="$PWD/$TDL_BUILD_DIR"
llvm="$KONAN_LLVM_HOME/bin"
compiler="$PWD/.github/scripts/konan-compiler-linux.sh"
release_flags="-Oz -DNDEBUG -flto=full -fno-asynchronous-unwind-tables -fno-unwind-tables"

cmake -S td -B td/build-host \
  -G Ninja \
  -DCMAKE_BUILD_TYPE=Release \
  -DTD_GENERATE_SOURCE_FILES=ON \
  -DBUILD_TESTING=OFF
cmake --build td/build-host --target prepare_cross_compiling --parallel

mkdir -p "$build"
ln -sf "$llvm/llvm-ar" "$build/llvm-ranlib"
cmake -S td -B "$build" \
  -G Ninja \
  -DCMAKE_BUILD_TYPE=Release \
  "${cmake_args[@]}" \
  "-DCMAKE_ARCHIVE_OUTPUT_DIRECTORY=$build/libs" \
  "-DCMAKE_C_COMPILER=$compiler;clang" \
  "-DCMAKE_CXX_COMPILER=$compiler;clang++" \
  "-DCMAKE_AR=$llvm/llvm-ar" \
  "-DCMAKE_RANLIB=$build/llvm-ranlib" \
  "-DCMAKE_C_FLAGS_RELEASE=$release_flags" \
  "-DCMAKE_CXX_FLAGS_RELEASE=$release_flags" \
  -DTD_ENABLE_PCH=ON \
  "-DCMAKE_PROJECT_TDLib_INCLUDE=$PWD/.github/scripts/td-dependencies.cmake" \
  -DBUILD_TESTING=OFF
cmake --build "$build" --target tdjson_static --parallel
