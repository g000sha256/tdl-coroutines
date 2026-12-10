#!/usr/bin/env bash

set -euo pipefail

zlib_install_directory="${1:?Zlib install directory is required}"

cmake -S td -B td/build -DTD_GENERATE_SOURCE_FILES=ON
cmake --build td/build
td/example/ios/build.sh \
  "-DZLIB_INCLUDE_DIR=$zlib_install_directory/include" \
  "-DZLIB_LIBRARY=$zlib_install_directory/lib/libz.a"
