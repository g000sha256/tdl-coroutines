#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/apple.sh
source .github/scripts/dependencies/openssl.sh

set_up_apple_clang macos
build_openssl "$root" "darwin64-$TDL_ARCH" "--config=$scripts/openssl-watchos.conf"
