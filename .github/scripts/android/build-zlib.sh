#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/android.sh
source .github/scripts/dependencies/zlib.sh

for abi in "${abis[@]}"; do
  build_zlib "$root/$abi" -G Ninja \
    "-DCMAKE_TOOLCHAIN_FILE=$ndk_dir/build/cmake/android.toolchain.cmake" \
    "-DANDROID_ABI=$abi" \
    "-DANDROID_PLATFORM=android-$TDL_ANDROID_API_LEVEL"
done
