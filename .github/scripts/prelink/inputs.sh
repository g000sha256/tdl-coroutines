#!/usr/bin/env bash

export LC_ALL=C
deps="$PWD/td/build-deps/install/lib"
scripts="$PWD/.github/scripts"
exports="$PWD/td/tdclientjson_export_list"

prepare_inputs() {
  local zlib="$1"
  cd "$PWD/$TDL_BUILD_DIR"
  inputs=(libs/libtd*.a "$deps/libssl.a" "$deps/libcrypto.a" "$deps/$zlib")
}
