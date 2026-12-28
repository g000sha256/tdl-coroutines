#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/linux.sh
source .github/scripts/dependencies/openssl.sh

set_up_konan_linux

build_openssl "$root" "$TDL_OPENSSL_TARGET"
