#!/usr/bin/env bash

set -euo pipefail

source "$(dirname "$0")/config.sh"

source_dir="$PWD/native-dependencies/openssl"
export SOURCE_DATE_EPOCH=1
export ANDROID_NDK_ROOT="$ndk_dir"
export PATH="$ndk_bin:$PATH"

for abi in "${abis[@]}"; do
  case "$abi" in
    arm64-v8a)   target=(android-arm64) ;;
    armeabi-v7a) target=(android-arm -D__ARM_MAX_ARCH__=8) ;;
    x86_64)      target=(android-x86_64) ;;
    x86)         target=(android-x86) ;;
  esac

  mkdir -p "$build_dir/openssl/$abi"
  cd "$build_dir/openssl/$abi"
  perl "$source_dir/Configure" "${target[@]}" -U__ANDROID_API__ "-D__ANDROID_API__=$TDL_ANDROID_API_LEVEL" \
    no-apps no-module no-shared no-tests -fPIC -ffunction-sections -fdata-sections \
    --prefix="$deps_dir/$abi" --libdir=lib --openssldir=/etc/ssl
  make -s -j"$(getconf _NPROCESSORS_ONLN)" build_libs
  make -s install_dev
done
