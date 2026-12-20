#!/usr/bin/env bash

set -euo pipefail

build="${1:?Build directory is required}"
archive="$build/libtdjson.a"
llvm="$KONAN_LLVM_HOME/bin"
export LC_ALL=C

"$llvm/ld.lld" -r @"$build/roots" --trace "$archive" -o "$build/before-pruning.o" \
  | sed -nE 's/^.*\.a\((.*)\)$/\1/p' | sort -u > "$build/used-objects"
grep -Fxq tdjson.o "$build/used-objects"
"$llvm/llvm-ar" t "$archive" | sort -u | comm -23 - "$build/used-objects" > "$build/unused-objects"
"$llvm/llvm-ar" d "$archive" @"$build/unused-objects"

"$llvm/ld.lld" -r @"$build/roots" "$archive" -o "$build/after-pruning.o"
cmp "$build/before-pruning.o" "$build/after-pruning.o"
