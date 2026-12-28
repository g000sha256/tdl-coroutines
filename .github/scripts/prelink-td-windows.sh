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
  | "$llvm/clang" --target="$KONAN_TARGET_TRIPLE" -x ir - -c -Oz -fno-addrsig \
      -fno-function-sections -fno-data-sections -o tdjson.o
archive_tdjson "$KONAN_MINGW/bin/nm"

"$llvm/clang" --driver-mode=g++ --target="$KONAN_TARGET_TRIPLE" --sysroot="$KONAN_MINGW" \
  -fuse-ld=lld -shared -static-libgcc -static-libstdc++ \
  -Wl,--exclude-all-symbols,--no-insert-timestamp api.def libtdjson.a \
  -lcrypt32 -lpsapi -lmswsock -lws2_32 -lbcrypt -Wl,-Bstatic -lssp -lwinpthread -Wl,-Bdynamic \
  -o tdjson.dll
