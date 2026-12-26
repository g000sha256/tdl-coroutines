#!/usr/bin/env bash

set -euo pipefail

read -r -a cmake_args <<< "$TDL_CMAKE_ARGS"
cmake -S native-dependencies/zlib -B "native-dependencies/zlib/build-linux-$TDL_LINUX_ARCH" \
  -G Ninja \
  -DCMAKE_BUILD_TYPE=Release \
  "${cmake_args[@]}" \
  -DCMAKE_INSTALL_PREFIX="$RUNNER_TEMP/konan-native-deps" \
  -DCMAKE_C_COMPILER="$GITHUB_WORKSPACE/.github/scripts/konan-compiler-linux.sh;clang" \
  -DCMAKE_AR="$KONAN_TOOLCHAIN/$KONAN_TARGET_TRIPLE/bin/ar" \
  -DCMAKE_RANLIB="$KONAN_TOOLCHAIN/$KONAN_TARGET_TRIPLE/bin/ranlib" \
  -DCMAKE_POSITION_INDEPENDENT_CODE=ON \
  -DZLIB_BUILD_SHARED=OFF \
  -DZLIB_BUILD_TESTING=OFF
cmake --build "native-dependencies/zlib/build-linux-$TDL_LINUX_ARCH" --target install --parallel
