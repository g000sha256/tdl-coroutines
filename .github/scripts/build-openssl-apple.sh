#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/apple.sh
source .github/scripts/dependencies/openssl.sh

case "$TDL_SDK" in
  macosx)                       os=macos ;;
  iphoneos|iphonesimulator)     os=ios ;;
  appletvos|appletvsimulator)   os=tvos ;;
  watchos|watchsimulator)       os=watchos ;;
  *) echo "::error::Unsupported Apple SDK: $TDL_SDK"; exit 1 ;;
esac
case "$TDL_SDK/$TDL_ARCH" in
  macosx/*) target="darwin64-$TDL_ARCH" ;;
  *simulator/*) target="iossimulator-$TDL_ARCH-xcrun" ;;
  watchos/arm64_32) target=watchos-arm64_32 ;;
  */arm64) target=ios64-xcrun ;;
  *) echo "::error::Unsupported architecture for $TDL_SDK: $TDL_ARCH"; exit 1 ;;
esac

set_up_apple_clang "$os"
build_openssl "$root" "$target" "--config=$scripts/openssl-watchos.conf"
