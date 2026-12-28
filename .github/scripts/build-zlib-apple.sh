#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/apple.sh
source .github/scripts/dependencies/zlib.sh

case "$TDL_SDK" in
  macosx)                       system=Darwin ;;
  iphoneos|iphonesimulator)     system=iOS ;;
  appletvos|appletvsimulator)   system=tvOS ;;
  watchos|watchsimulator)       system=watchOS ;;
  *) echo "::error::Unsupported Apple SDK: $TDL_SDK"; exit 1 ;;
esac

build_zlib "$root" "-DCMAKE_SYSTEM_NAME=$system" "${apple_cmake_args[@]}"
