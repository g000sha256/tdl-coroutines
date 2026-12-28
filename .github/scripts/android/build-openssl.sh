#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/android.sh
source .github/scripts/dependencies/openssl.sh

for abi in "${abis[@]}"; do
  case "$abi" in
    arm64-v8a)   target=(android-arm64) ;;
    armeabi-v7a) target=(android-arm -D__ARM_MAX_ARCH__=8) ;;
    x86_64)      target=(android-x86_64) ;;
    x86)         target=(android-x86) ;;
    *) echo "::error::Unsupported Android ABI: $abi"; exit 1 ;;
  esac
  build_openssl "$root/$abi" "${target[@]}" -U__ANDROID_API__ "-D__ANDROID_API__=$TDL_ANDROID_API_LEVEL"
done
