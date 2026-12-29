#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/windows.sh
source .github/scripts/dependencies/zlib.sh

set_up_mingw

if command -v cygpath >/dev/null; then
  zlib_launcher="$(cygpath -m "$zlib_launcher")"
fi
build_zlib "$root" "${target_args[@]}"
