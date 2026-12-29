#!/usr/bin/env bash

set -euo pipefail

KONAN_DIRECTORY="$(cygpath -u "$USERPROFILE")/.konan"
KONAN_PROPERTIES="$(cygpath -u "$KONAN_HOME")/konan/konan.properties"
KONAN_MINGW_NAME="$(sed -n 's/^toolchainDependency.mingw_x64 = //p' "$KONAN_PROPERTIES")"
KONAN_LLVM_NAME="$(sed -n 's/^llvm.mingw_x64.user=//p' "$KONAN_PROPERTIES")"
KONAN_MINGW="$KONAN_DIRECTORY/dependencies/$KONAN_MINGW_NAME"
KONAN_LLVM_HOME="$KONAN_DIRECTORY/dependencies/$KONAN_LLVM_NAME"

test -x "$KONAN_LLVM_HOME/bin/clang.exe"
test -x "$KONAN_LLVM_HOME/bin/ld.lld.exe"
test -x "$KONAN_LLVM_HOME/bin/llvm-ar.exe"
test -x "$KONAN_MINGW/bin/nm.exe"
test -x "$KONAN_MINGW/bin/objcopy.exe"

echo "KONAN_MINGW=$KONAN_MINGW" >> "$GITHUB_ENV"
echo "KONAN_LLVM_HOME=$KONAN_LLVM_HOME" >> "$GITHUB_ENV"
echo "KONAN_CC=$KONAN_LLVM_HOME/bin/clang.exe --target=$KONAN_TARGET_TRIPLE --sysroot=$(cygpath -m "$KONAN_MINGW")" >> "$GITHUB_ENV"
