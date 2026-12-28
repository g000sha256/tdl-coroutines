#!/usr/bin/env bash

source .github/scripts/dependencies/config.sh

set_up_msvc() {
  cflags="/O1 /Gw /GL /DNDEBUG /Brepro"
}

set_up_mingw() {
  cflags="$clang_flags -flto=full -fno-stack-protector"
  llvm="$KONAN_LLVM_HOME/bin"
  export PATH="$llvm:$KONAN_MINGW/bin:$PATH"
  mkdir -p "$root"
  cp "$llvm/llvm-ar.exe" "$root/llvm-ranlib.exe"
  export AR="$llvm/llvm-ar.exe" RANLIB="$root/llvm-ranlib.exe"
}
