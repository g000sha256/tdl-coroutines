#!/usr/bin/env bash

zlib_launcher="$scripts/compile-zlib.cmake"

build_zlib() {
  local build="$1/zlib" prefix="$1/install"
  shift
  if [[ -n "$zlib_launcher" ]]; then
    set -- "$@" "-DCMAKE_C_COMPILER_LAUNCHER=cmake;-P;$zlib_launcher;--"
  fi

  cmake -S "$sources/zlib" -B "$build" "$@" \
    -DCMAKE_BUILD_TYPE=Release \
    "-DCMAKE_C_FLAGS_RELEASE=$cflags" \
    -DCMAKE_POSITION_INDEPENDENT_CODE=ON \
    "-DCMAKE_INSTALL_PREFIX=$prefix" \
    -DCMAKE_INSTALL_LIBDIR=lib \
    -DZLIB_BUILD_STATIC=ON \
    -DZLIB_BUILD_SHARED=OFF \
    -DZLIB_BUILD_TESTING=OFF
  cmake --build "$build" --config Release --target install --parallel
  report_archives "$prefix"/lib/libz*.*
}
