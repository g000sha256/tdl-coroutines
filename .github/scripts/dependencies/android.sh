#!/usr/bin/env bash

source .github/scripts/dependencies/config.sh
source "$scripts/android/config.sh"

cflags="$clang_flags -flto=full -ffunction-sections -fdata-sections -g0"
export ANDROID_NDK_ROOT="$ndk_dir"
export PATH="$ndk_bin:$cmake_bin:$PATH"
