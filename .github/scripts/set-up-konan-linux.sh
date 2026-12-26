#!/usr/bin/env bash

set -euo pipefail

./gradlew --configure-on-demand :tdl-coroutines:downloadKotlinNativeDistribution

KOTLIN_VERSION="$(sed -n 's/^kotlin = "\([^"]*\)"/\1/p' catalog.toml)"
KONAN_HOME="$HOME/.konan/kotlin-native-prebuilt-linux-x86_64-$KOTLIN_VERSION"
KONAN_PROPERTIES="$KONAN_HOME/konan/konan.properties"

"$KONAN_HOME/bin/run_konan" clang clang "linux_$TDL_LINUX_ARCH" --version

KONAN_LLVM_NAME="$(sed -n 's/^llvm.linux_x64.user=//p' "$KONAN_PROPERTIES")"
KONAN_TOOLCHAIN_NAME="$(sed -n "s/^toolchainDependency.linux_$TDL_LINUX_ARCH = //p" "$KONAN_PROPERTIES")"
KONAN_LLVM_HOME="$HOME/.konan/dependencies/$KONAN_LLVM_NAME"
KONAN_TOOLCHAIN="$HOME/.konan/dependencies/$KONAN_TOOLCHAIN_NAME"

test -x "$KONAN_LLVM_HOME/bin/clang"
test -x "$KONAN_LLVM_HOME/bin/ld.lld"
test -x "$KONAN_LLVM_HOME/bin/llvm-ar"
test -x "$KONAN_TOOLCHAIN/$KONAN_TARGET_TRIPLE/bin/ar"

echo "KONAN_LLVM_HOME=$KONAN_LLVM_HOME" >> "$GITHUB_ENV"
echo "KONAN_TOOLCHAIN=$KONAN_TOOLCHAIN" >> "$GITHUB_ENV"
