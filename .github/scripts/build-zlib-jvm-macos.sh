#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/apple.sh
source .github/scripts/dependencies/zlib.sh

build_zlib "$root" -DCMAKE_SYSTEM_NAME=Darwin "${apple_cmake_args[@]}"
