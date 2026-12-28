#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/linux.sh
source .github/scripts/dependencies/zlib.sh

set_up_jvm_linux

build_zlib "$root" -G Ninja -DCMAKE_TRY_COMPILE_TARGET_TYPE=STATIC_LIBRARY \
  "-DCMAKE_AR=$AR" "-DCMAKE_RANLIB=$RANLIB"
