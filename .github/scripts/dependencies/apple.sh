#!/usr/bin/env bash

source .github/scripts/dependencies/config.sh

cflags="$clang_flags -flto=thin"
archive_normalizer="$scripts/normalize-apple-archive.py"

set_up_apple_clang() {
  local triple="$TDL_ARCH-apple-$1$TDL_DEPLOYMENT_TARGET"
  if [[ "$TDL_SDK" == *simulator ]]; then
    triple+="-simulator"
  fi
  export CC="xcrun --sdk $TDL_SDK clang -target $triple"
}

apple_cmake_args=(
  "-DCMAKE_OSX_SYSROOT=$TDL_SDK"
  "-DCMAKE_OSX_ARCHITECTURES=$TDL_ARCH"
  "-DCMAKE_OSX_DEPLOYMENT_TARGET=$TDL_DEPLOYMENT_TARGET"
)

prepare_td_sources() {
  cmake -S td -B td/build-host -DTD_GENERATE_SOURCE_FILES=ON
  cmake --build td/build-host --target prepare_cross_compiling
}
