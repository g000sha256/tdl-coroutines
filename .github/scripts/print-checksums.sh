#!/usr/bin/env bash

set -euo pipefail

: "${1:?At least one binary is required}"

if command -v sha256sum >/dev/null; then
  sha256=(sha256sum)
else
  sha256=(shasum -a 256)
fi

for file in "$@"; do
  size=$(wc -c < "$file")
  checksum=$("${sha256[@]}" "$file")
  printf '%9d bytes  %s  %s\n' "$size" "${checksum%% *}" "$file"
done
