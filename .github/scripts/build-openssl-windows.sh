#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/windows.sh
source .github/scripts/dependencies/openssl.sh

set_up_mingw

export CC="$KONAN_CC"
build_openssl "$root" mingw64 no-asm
