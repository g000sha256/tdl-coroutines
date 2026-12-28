#!/usr/bin/env bash

set -euo pipefail

source "$(dirname "$0")/config.sh"

export PATH="$cmake_bin:$PATH"

cmake -S td -B "$build_dir/host" -DTD_GENERATE_SOURCE_FILES=ON
cmake --build "$build_dir/host" --target prepare_cross_compiling

for abi in "${abis[@]}"; do
  cmake -S .github/scripts/android -B "$build_dir/$abi" -G Ninja \
    "-DCMAKE_TOOLCHAIN_FILE=$ndk_dir/build/cmake/android.toolchain.cmake" \
    -DCMAKE_BUILD_TYPE=Release \
    "-DANDROID_ABI=$abi" \
    "-DANDROID_PLATFORM=android-$TDL_ANDROID_API_LEVEL" \
    -DANDROID_STL=c++_static \
    "-DTD_API_JAVA_PACKAGE=$TD_API_JAVA_PACKAGE" \
    -DTD_ENABLE_PCH=ON
  cmake --build "$build_dir/$abi" --target tdjson_static tdjni_bridge
done

pids=()
for abi in "${abis[@]}"; do
  cmake --build "$build_dir/$abi" --target tdjni &
  pids+=("$!")
done
status=0
for pid in "${pids[@]}"; do
  wait "$pid" || status=1
done
if (( status )); then exit 1; fi

for abi in "${abis[@]}"; do
  mkdir -p "$build_dir/libs/$abi"
  library="$build_dir/libs/$abi/$TDL_LIBRARY"
  "$ndk_bin/llvm-strip" --strip-debug --strip-unneeded "$build_dir/$abi/$TDL_LIBRARY" -o "$library"

  imports="$("$ndk_bin/llvm-readelf" -d "$library")"
  if grep -Eq 'NEEDED.*\[lib(crypto|ssl|z)\.so' <<< "$imports"; then
    echo "::error::The $abi JNI library dynamically links to OpenSSL or zlib"
    exit 1
  fi
  "$ndk_bin/llvm-nm" -D --defined-only "$library" | awk '{print $NF}' | diff -u <(echo JNI_OnLoad) -
done
