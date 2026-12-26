#!/usr/bin/env bash

set -euo pipefail

build="${1:?Build directory is required}"
destination="${2:?Destination directory is required}"

rm -rf "$destination"
mkdir -p "$destination/include/td/telegram" "$destination/libs"
cp "$build/td/telegram/tdjson_export.h" "$destination/include/td/telegram/"
cp "$build/libtdjson.a" "$destination/libs/"
