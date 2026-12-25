#!/usr/bin/env bash

set -euo pipefail

source "$(dirname "$0")/config.sh"

export PATH="$cmake_bin:$PATH"

for abi in "${abis[@]}"; do
  cmake -S native-dependencies/zlib -B "$build_dir/zlib/$abi" -G Ninja \
    "-DCMAKE_TOOLCHAIN_FILE=$ndk_dir/build/cmake/android.toolchain.cmake" \
    "-DANDROID_ABI=$abi" \
    "-DANDROID_PLATFORM=android-$TDL_ANDROID_API_LEVEL" \
    -DCMAKE_BUILD_TYPE=Release \
    "-DCMAKE_INSTALL_PREFIX=$deps_dir/$abi" \
    -DCMAKE_INSTALL_LIBDIR=lib \
    -DCMAKE_POSITION_INDEPENDENT_CODE=ON \
    -DZLIB_BUILD_SHARED=OFF \
    -DZLIB_BUILD_TESTING=OFF
  cmake --build "$build_dir/zlib/$abi" --target install --parallel
done
