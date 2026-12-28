#!/usr/bin/env bash

scripts="$PWD/.github/scripts"
sources="$PWD/native-dependencies"
root="$PWD/td/build-deps"
clang_flags="-Oz -DNDEBUG -fno-common -fPIC"

archive_normalizer=""
report_archives() {
  if [[ -n "$archive_normalizer" ]]; then
    python3 "$archive_normalizer" "$@"
  fi
  bash "$scripts/print-checksums.sh" "$@"
}
