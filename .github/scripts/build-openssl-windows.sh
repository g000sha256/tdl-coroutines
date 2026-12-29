#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/windows.sh
source .github/scripts/dependencies/openssl.sh

set_up_mingw

cflags+=" -DOPENSSL_SMALL_FOOTPRINT"
if [[ "$cpu" == aarch64 ]]; then
  build_openssl "$root" mingw-arm64 "--config=$scripts/openssl-windows.conf" no-asm
else
  build_openssl "$root" mingw64 no-asm
fi
