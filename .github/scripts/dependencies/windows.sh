#!/usr/bin/env bash

source .github/scripts/dependencies/config.sh

set_up_mingw() {
  cflags="$clang_flags -flto=full"
  mkdir -p "$root"
  local exe=""
  if command -v cygpath >/dev/null; then
    exe=.exe
  fi
  if [[ -n "${TDL_LLVM_MINGW:-}" ]]; then
    llvm="$TDL_LLVM_MINGW/bin"
    cpu="$TDL_WINDOWS_CPU"
    compiler="$llvm/$cpu-w64-mingw32-clang"
    cxx="$compiler++"
    export CC="$compiler$exe" RANLIB="$llvm/llvm-ranlib$exe"
    target_args=()
  else
    # Keep the Kotlin/Native sysroot and libstdc++ ABI for the static archive.
    llvm="$KONAN_LLVM_HOME/bin"
    cpu=x86_64
    compiler="$llvm/clang"
    cxx="$compiler"
    cflags+=" -fno-stack-protector"
    cp "$llvm/llvm-ar$exe" "$root/llvm-ranlib$exe"
    export CC="$KONAN_CC" RANLIB="$root/llvm-ranlib$exe"
    target_args=(
      "-DCMAKE_C_COMPILER_TARGET=$KONAN_TARGET_TRIPLE"
      "-DCMAKE_CXX_COMPILER_TARGET=$KONAN_TARGET_TRIPLE"
      "-DCMAKE_SYSROOT=$KONAN_MINGW"
      "-DCMAKE_CXX_FLAGS=--driver-mode=g++ -fno-stack-protector"
      "-DCMAKE_C_FLAGS=-std=gnu17 -fno-stack-protector"
    )
  fi
  # Windows ARM64 stack walkers rely on the x29 frame chain.
  if [[ "$cpu" == aarch64 ]]; then
    frame_pointer=-fno-omit-frame-pointer
    cflags+=" $frame_pointer"
  else
    frame_pointer=-fomit-frame-pointer
  fi
  cxx+="$exe"
  export PATH="$llvm:$PATH" AR="$llvm/llvm-ar$exe"
  target_args+=(
    -G Ninja
    -DCMAKE_SYSTEM_NAME=Windows
    "-DCMAKE_SYSTEM_PROCESSOR=$cpu"
    -DCMAKE_TRY_COMPILE_TARGET_TYPE=STATIC_LIBRARY
    "-DCMAKE_C_COMPILER=$compiler$exe"
    "-DCMAKE_AR=$AR"
    "-DCMAKE_RANLIB=$RANLIB"
  )
}
