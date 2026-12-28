#!/usr/bin/env bash

set -euo pipefail

build="$PWD/$TDL_BUILD_DIR"
llvm="$KONAN_LLVM_HOME/bin"
export PATH="$llvm:$KONAN_MINGW/bin:$PATH"

mkdir -p "$build"
cp "$llvm/llvm-ar.exe" "$build/llvm-ranlib.exe"
cmake_args=(
  -G Ninja
  -DCMAKE_BUILD_TYPE=Release
  -DBUILD_TESTING=OFF
  "-DCMAKE_C_COMPILER=$llvm/clang.exe"
  "-DCMAKE_CXX_COMPILER=$llvm/clang.exe"
  "-DCMAKE_C_COMPILER_TARGET=$KONAN_TARGET_TRIPLE"
  "-DCMAKE_CXX_COMPILER_TARGET=$KONAN_TARGET_TRIPLE"
  "-DCMAKE_SYSROOT=$KONAN_MINGW"
  "-DCMAKE_C_FLAGS=-std=gnu17 -fno-stack-protector"
  "-DCMAKE_CXX_FLAGS=--driver-mode=g++ -fno-stack-protector"
  "-DCMAKE_AR=$llvm/llvm-ar.exe"
  "-DCMAKE_RANLIB=$build/llvm-ranlib.exe"
)

ssp="$(find "$KONAN_MINGW/lib/gcc" -name libssp.a -print -quit)"
test -n "$ssp"
cmake -S td -B td/build-host "${cmake_args[@]}" \
  -DTD_GENERATE_SOURCE_FILES=ON \
  -DTDUTILS_USE_EXTERNAL_DEPENDENCIES=OFF \
  "-DCMAKE_EXE_LINKER_FLAGS=-fuse-ld=bfd -Wl,--whole-archive,$(cygpath -m "$ssp"),--no-whole-archive"
cmake --build td/build-host --target prepare_cross_compiling --parallel

cmake -S td -B "$build" "${cmake_args[@]}" \
  -DCMAKE_SYSTEM_NAME=Windows \
  -DCMAKE_SYSTEM_PROCESSOR=x86_64 \
  -DCMAKE_TRY_COMPILE_TARGET_TYPE=STATIC_LIBRARY \
  "-DCMAKE_ARCHIVE_OUTPUT_DIRECTORY=$build/libs" \
  "-DCMAKE_C_FLAGS_RELEASE=-Oz -DNDEBUG -flto=full" \
  "-DCMAKE_CXX_FLAGS_RELEASE=-Oz -DNDEBUG -flto=full" \
  -DTD_ENABLE_PCH=ON \
  "-DCMAKE_PROJECT_TDLib_INCLUDE=$PWD/.github/scripts/td-dependencies.cmake"
cmake --build "$build" --target tdjson_static --parallel
