#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/windows.sh
source .github/scripts/dependencies/zlib.sh

set_up_mingw

zlib_launcher="$(cygpath -m "$zlib_launcher")"
build_zlib "$root" -G Ninja \
  -DCMAKE_SYSTEM_NAME=Windows -DCMAKE_SYSTEM_PROCESSOR=x86_64 \
  -DCMAKE_TRY_COMPILE_TARGET_TYPE=STATIC_LIBRARY \
  "-DCMAKE_C_COMPILER=$llvm/clang.exe" "-DCMAKE_C_COMPILER_TARGET=$KONAN_TARGET_TRIPLE" \
  "-DCMAKE_SYSROOT=$KONAN_MINGW" "-DCMAKE_AR=$AR" "-DCMAKE_RANLIB=$RANLIB"
