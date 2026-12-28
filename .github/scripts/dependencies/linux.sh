#!/usr/bin/env bash

source .github/scripts/dependencies/config.sh

cflags="$clang_flags -flto=full -ffunction-sections -fdata-sections -Qunused-arguments"

set_up_jvm_linux() {
  export CC=clang
  AR="$(command -v llvm-ar)"
  RANLIB="$(command -v llvm-ranlib)"
  export AR RANLIB
}

set_up_konan_linux() {
  mkdir -p "$root"
  ln -sf "$KONAN_LLVM_HOME/bin/llvm-ar" "$root/llvm-ranlib"
  export CC="$scripts/konan-compiler-linux.sh clang"
  export AR="$KONAN_LLVM_HOME/bin/llvm-ar" RANLIB="$root/llvm-ranlib"
}
