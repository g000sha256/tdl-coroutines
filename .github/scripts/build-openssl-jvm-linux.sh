#!/usr/bin/env bash

set -euo pipefail

target="${1:?OpenSSL target is required}"
deps="${2:?Dependencies directory is required}"

export SOURCE_DATE_EPOCH=1
cd native-dependencies/openssl
./Configure "$target" no-apps no-module no-shared no-tests -fPIC \
  --prefix="$deps/openssl" --libdir=lib --openssldir=/etc/ssl
make -j"$(nproc)" build_libs
make install_dev
