#!/usr/bin/env bash

set -euo pipefail

source_directory="${1:?Source directory is required}"
build_directory="${2:?Build directory is required}"
sdk="${3:?Apple SDK is required}"
architecture="${4:?Architecture is required}"
deployment_target="${5:?Deployment target is required}"

case "$sdk" in
  macosx)                       platform=macos ;;
  iphoneos|iphonesimulator)     platform=ios ;;
  appletvos|appletvsimulator)   platform=tvos ;;
  watchos|watchsimulator)       platform=watchos ;;
  *)
    echo "::error::Unsupported Apple SDK: $sdk"
    exit 1
    ;;
esac

triple="$architecture-apple-$platform$deployment_target"
case "$sdk/$architecture" in
  macosx/*) target="darwin64-$architecture" ;;
  *simulator/*)
    triple="$triple-simulator"
    target="iossimulator-$architecture-xcrun"
    ;;
  watchos/arm64_32) target=watchos-arm64_32 ;;
  */arm64) target=ios64-xcrun ;;
  *)
    echo "::error::Unsupported architecture for $sdk: $architecture"
    exit 1
    ;;
esac

source_directory="$(cd "$source_directory" && pwd)"
script_directory="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$build_directory"
cd "$build_directory"

export SOURCE_DATE_EPOCH=1 ZERO_AR_DATE=1
export CC="xcrun --sdk $sdk clang -target $triple"
perl "$source_directory/Configure" "$target" \
  --config="$script_directory/openssl-watchos.conf" \
  no-apps no-module no-shared no-tests \
  --prefix="$PWD/install" --libdir=lib --openssldir=/etc/ssl
make -j"$(getconf _NPROCESSORS_ONLN)" build_libs
make install_dev
