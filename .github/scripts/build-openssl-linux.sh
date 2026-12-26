#!/usr/bin/env bash

set -euo pipefail

export CC="$GITHUB_WORKSPACE/.github/scripts/konan-compiler-linux.sh clang"
export AR="$KONAN_TOOLCHAIN/$KONAN_TARGET_TRIPLE/bin/ar"
export RANLIB="$KONAN_TOOLCHAIN/$KONAN_TARGET_TRIPLE/bin/ranlib"

cd native-dependencies/openssl
./Configure "$TDL_OPENSSL_TARGET" \
  no-module \
  no-shared \
  no-tests \
  --prefix="$RUNNER_TEMP/konan-native-deps" \
  --libdir=lib
make -j"$(nproc)" build_libs
make install_sw
