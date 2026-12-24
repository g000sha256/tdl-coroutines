#!/usr/bin/env bash

set -euo pipefail

target="${1:?OpenSSL target is required}"
deps="${2:?Dependencies directory is required}"

export SOURCE_DATE_EPOCH=1
(
  cd native-dependencies/openssl
  ./Configure "$target" no-apps no-module no-shared no-tests -fPIC \
    --prefix="$deps/openssl" --libdir=lib --openssldir=/etc/ssl
  make -j"$(nproc)" build_libs
  make install_dev
)

cmake -S native-dependencies/zlib -B "$deps/zlib-build" \
  -DCMAKE_BUILD_TYPE=Release \
  "-DCMAKE_INSTALL_PREFIX=$deps/zlib" \
  -DCMAKE_INSTALL_LIBDIR=lib \
  -DCMAKE_POSITION_INDEPENDENT_CODE=ON \
  -DZLIB_BUILD_SHARED=OFF \
  -DZLIB_BUILD_TESTING=OFF
cmake --build "$deps/zlib-build" --target install --parallel
