#!/usr/bin/env bash

build_dir="$PWD/td/build-android"
sdk_dir="$build_dir/sdk"
ndk_dir="$sdk_dir/ndk/$TDL_ANDROID_NDK_VERSION"
cmake_bin="$sdk_dir/cmake/$TDL_ANDROID_CMAKE_VERSION/bin"
deps_dir="$build_dir/deps"
abis=(arm64-v8a armeabi-v7a x86_64 x86)

case "$OSTYPE" in
  darwin*) sdk_os=mac; ndk_host=darwin-x86_64 ;;
  linux*) sdk_os=linux; ndk_host=linux-x86_64 ;;
  msys*) sdk_os=win; ndk_host=windows-x86_64 ;;
esac

ndk_bin="$ndk_dir/toolchains/llvm/prebuilt/$ndk_host/bin"
