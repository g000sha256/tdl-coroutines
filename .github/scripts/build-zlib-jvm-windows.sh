#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/windows.sh
source .github/scripts/dependencies/zlib.sh

set_up_msvc

export MSYS2_ARG_CONV_EXCL='-DCMAKE_C_FLAGS_RELEASE='
zlib_launcher=""
build_zlib "$root" -A "$TDL_WINDOWS_PLATFORM"
