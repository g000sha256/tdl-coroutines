#!/usr/bin/env bash

set -euo pipefail

cd "${1:?Build directory is required}"
llvm="$KONAN_LLVM_HOME/bin"
export LC_ALL=C

link_tdjson() {
  "$llvm/clang" --driver-mode=g++ --target="$KONAN_TARGET_TRIPLE" --sysroot="$KONAN_MINGW" \
    -fuse-ld=lld -shared -static-libgcc -static-libstdc++ \
    -Wl,--exclude-all-symbols,--no-insert-timestamp "$@" api.def libtdjson.a \
    -lcrypt32 -lpsapi -lmswsock -lws2_32 -lbcrypt -Wl,-Bstatic -lssp -lwinpthread -Wl,-Bdynamic \
    -o tdjson.dll
}

if ! link_tdjson -Wl,--verbose > link.log 2>&1; then
  tail -50 link.log >&2
  echo "::error::Failed to link tdjson.dll before pruning"
  exit 1
fi

mv tdjson.dll before-pruning.dll
sed -nE 's/^.*Reading libtdjson\.a\((.*)\)\r?$/\1/p' link.log | sort -u > used-objects
grep -Fxq tdjson.o used-objects
"$llvm/llvm-ar" t libtdjson.a | tr -d '\r' | sort -u | comm -23 - used-objects > unused-objects
"$llvm/llvm-ar" d libtdjson.a @unused-objects

link_tdjson
cmp before-pruning.dll tdjson.dll
