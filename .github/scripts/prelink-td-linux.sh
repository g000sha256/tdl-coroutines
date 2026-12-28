#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/prelink/inputs.sh
source .github/scripts/prelink/llvm.sh

tools="$KONAN_TOOLCHAIN/$KONAN_TARGET_TRIPLE/bin"
prepare_inputs libz.a
prepare_llvm_exports
{
  echo '{ global:'
  sed 's/$/;/' exports
  echo 'local: *; };'
} > exports.map

"$llvm/ld.lld" -shared --lto-O0 --lto-emit-llvm --version-script=exports.map @roots \
  "${inputs[@]}" -o tdjson.bc
"$llvm/clang" --target="$KONAN_TARGET_TRIPLE" -c -Oz -fPIC \
  -fno-addrsig -fno-unique-section-names -fno-function-sections -fno-data-sections \
  tdjson.bc -o tdjson.full.o
"$llvm/ld.lld" -r -x -S --force-group-allocation tdjson.full.o "$deps/libcrypto.a" -o tdjson.linked.o
"$tools/ld.bfd" -r -d tdjson.linked.o -o tdjson.allocated.o
"$tools/objcopy" --keep-global-symbols=exports tdjson.allocated.o tdjson.o
"$scripts/konan-compiler-linux.sh" clang++ -shared -Wl,-z,defs tdjson.o -lpthread -ldl -lrt -o tdjson.so
archive_tdjson "$tools/nm"
