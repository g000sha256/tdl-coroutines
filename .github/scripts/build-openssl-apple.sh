#!/usr/bin/env bash

set -euo pipefail

build_directory="${1:?Build directory is required}"
sdk="${2:?Apple SDK is required}"
architecture="${3:?Architecture is required}"
deployment_target="${4:?Deployment target is required}"

case "$sdk" in
  macosx)           platform=macOS ;;
  iphoneos)         platform=iOS ;;
  iphonesimulator)  platform=iOS-simulator ;;
  appletvos)        platform=tvOS ;;
  appletvsimulator) platform=tvOS-simulator ;;
  watchos)          platform=watchOS ;;
  watchsimulator)   platform=watchOS-simulator ;;
  *) echo "Unsupported Apple SDK: $sdk" >&2; exit 1 ;;
esac

revision=6f43aba0ddd5a9f52f39775d0141bd4363614020
source_directory="$build_directory/Python-Apple-support-$deployment_target"
mkdir -p "$source_directory"
curl -fsSL --retry 3 "https://raw.githubusercontent.com/beeware/Python-Apple-support/$revision/Makefile" \
  -o "$source_directory/Makefile"
patch -d "$source_directory" -p1 < td/example/ios/Python-Apple-support.patch

SOURCE_DATE_EPOCH=1 ZERO_AR_DATE=1 make -C "$source_directory" "OpenSSL-$platform" \
  "TARGETS-$platform=$sdk.$architecture" \
  "VERSION_MIN-${platform%-simulator}=$deployment_target"

openssl="$source_directory/merge/$platform/openssl"
mkdir -p "$build_directory/install/lib"
cp "$openssl/lib/libcrypto.a" "$openssl/lib/libssl.a" "$build_directory/install/lib/"
cp -R "$openssl/include" "$build_directory/install/"
