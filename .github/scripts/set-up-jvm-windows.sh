#!/usr/bin/env bash

set -euo pipefail

version=20261215
case "$TDL_WINDOWS_ARCH" in
  x64)
    cpu=x86_64
    sha256=3a8a99a53ba23f48e8f9c41214e3170a97aeb1b0b7d9dd2eb4e2c514669a2797
    ;;
  arm64)
    cpu=aarch64
    sha256=229e7ee3a76c1a8a1814691508bbd1671976262f7b63b9c260aeac3bad047bc6
    ;;
  *) echo "::error::Unsupported Windows architecture: $TDL_WINDOWS_ARCH"; exit 1 ;;
esac

name="llvm-mingw-$version-ucrt-$cpu"
curl -fsSL --retry 3 "https://github.com/mstorsjo/llvm-mingw/releases/download/$version/$name.zip" -o "$name.zip"
echo "$sha256  $name.zip" | sha256sum -c -
unzip -q "$name.zip"

echo "TDL_LLVM_MINGW=$PWD/$name" >> "$GITHUB_ENV"
echo "TDL_WINDOWS_CPU=$cpu" >> "$GITHUB_ENV"
