#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/prelink/inputs.sh
source .github/scripts/prelink/llvm.sh

prepare_inputs libzs.a
prepare_llvm_exports
{
  echo EXPORTS
  cat exports
} > api.def

"$llvm/ld.lld" -m i386pep -shared --exclude-all-symbols \
  -Xlink=-force:unresolved -Xlink=-noentry -plugin-opt=emit-llvm --lto-O0 \
  api.def @roots "${inputs[@]}" -o tdjson.bc
"$llvm/clang" --target="$KONAN_TARGET_TRIPLE" -S -emit-llvm -Xclang -disable-llvm-passes tdjson.bc -o - \
  | sed -e '/^define internal /s/ comdat / /' -e '/^@[^ ]* = internal /s/, comdat, align /, align /' \
  | "$llvm/clang" --target="$KONAN_TARGET_TRIPLE" -x ir - -c -Oz -Xclang -fmerge-functions \
      -fno-addrsig -fno-function-sections -fno-data-sections -o tdjson.full.o

# Shorten names of symbols needed by relocations. COFF stores up to eight bytes inline.
"$KONAN_MINGW/bin/nm" --defined-only tdjson.full.o | tr -d '\r' \
  | awk '$2 ~ /^[tbrd]$/ && $3 !~ /^\./ && length($3) > 8 { print $3, "L" NR }' > locals
"$KONAN_MINGW/bin/objcopy" --strip-unneeded --redefine-syms=locals tdjson.full.o tdjson.o
archive_tdjson "$KONAN_MINGW/bin/nm"

"$llvm/clang" --driver-mode=g++ --target="$KONAN_TARGET_TRIPLE" --sysroot="$KONAN_MINGW" \
  -fuse-ld=lld -shared -static-libgcc -static-libstdc++ \
  -Wl,--exclude-all-symbols,--no-insert-timestamp api.def libtdjson.a \
  -lcrypt32 -lpsapi -lmswsock -lws2_32 -lbcrypt -Wl,-Bstatic -lssp -lwinpthread -Wl,-Bdynamic \
  -o tdjson.dll
