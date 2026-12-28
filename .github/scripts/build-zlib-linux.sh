#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/linux.sh
source .github/scripts/dependencies/zlib.sh

set_up_konan_linux

read -r -a target_args <<< "$TDL_CMAKE_ARGS"
build_zlib "$root" -G Ninja -DCMAKE_TRY_COMPILE_TARGET_TYPE=STATIC_LIBRARY \
  "${target_args[@]}" \
  "-DCMAKE_C_COMPILER=$scripts/konan-compiler-linux.sh;clang" \
  "-DCMAKE_AR=$AR" "-DCMAKE_RANLIB=$RANLIB"
