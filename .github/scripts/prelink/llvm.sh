#!/usr/bin/env bash

llvm="$KONAN_LLVM_HOME/bin"

prepare_llvm_exports() {
  sed -e 's/^_//' -e 's/[[:space:]]*$//' "$exports" | sort > exports
  sed 's/^/--undefined=/' exports > roots
}

archive_tdjson() {
  local nm="$1"
  "$nm" -g --defined-only tdjson.o | tr -d '\r' \
    | awk '$NF !~ /^\.refptr\./ {print $NF}' | sort | diff -u exports -
  "$llvm/llvm-ar" rcsD tdjson.new.a tdjson.o
  mv tdjson.new.a libtdjson.a
}
