#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/apple.sh

build="$PWD/$TDL_BUILD_DIR"

case "$TDL_SDK" in
  macosx)           ;;
  iphoneos)         ios_platform=OS ;;
  iphonesimulator)  ios_platform=SIMULATOR ;;
  appletvos)        ios_platform=TVOS ;;
  appletvsimulator) ios_platform=TVSIMULATOR ;;
  watchos)          ios_platform=WATCHOS ;;
  watchsimulator)   ios_platform=WATCHSIMULATOR ;;
  *)
    echo "::error::Unsupported Apple SDK: $TDL_SDK"
    exit 1
    ;;
esac

prepare_td_sources

if [[ "$TDL_SDK" == macosx ]]; then
  platform_args=(-DCMAKE_SYSTEM_NAME=Darwin "${apple_cmake_args[@]}")
else
  platform_args=(
    "-DCMAKE_TOOLCHAIN_FILE=$PWD/td/CMake/iOS.cmake"
    "-DCMAKE_OSX_ARCHITECTURES=$TDL_ARCH"
    "-DIOS_PLATFORM=$ios_platform"
    "-DIOS_DEPLOYMENT_TARGET=$TDL_DEPLOYMENT_TARGET"
  )
fi

cmake -S td -B "$build" \
  "${platform_args[@]}" \
  "-DCMAKE_ARCHIVE_OUTPUT_DIRECTORY=$build/libs" \
  -DCMAKE_BUILD_TYPE=Release \
  "-DCMAKE_C_FLAGS_RELEASE=-Oz -DNDEBUG -flto=thin" \
  "-DCMAKE_CXX_FLAGS_RELEASE=-Oz -DNDEBUG -flto=thin" \
  -DTD_ENABLE_PCH=ON \
  "-DCMAKE_PROJECT_TDLib_INCLUDE=$PWD/.github/scripts/td-dependencies.cmake"
cmake --build "$build" --target tdjson_static
