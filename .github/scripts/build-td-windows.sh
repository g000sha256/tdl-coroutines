#!/usr/bin/env bash

set -euo pipefail

openssl="${1:?OpenSSL directory is required}"
zlib="${2:?zlib directory is required}"
build="$PWD/td/build-windows"
llvm="$KONAN_LLVM_HOME/bin"
export PATH="$llvm:$KONAN_MINGW/bin:$PATH"

mkdir -p "$build"
cp "$llvm/llvm-ar.exe" "$build/llvm-ranlib.exe"
cmake_args=(
  -G Ninja
  -DCMAKE_BUILD_TYPE=Release
  -DBUILD_TESTING=OFF
  "-DCMAKE_C_COMPILER=$llvm/clang.exe"
  "-DCMAKE_CXX_COMPILER=$llvm/clang.exe"
  "-DCMAKE_C_COMPILER_TARGET=$KONAN_TARGET_TRIPLE"
  "-DCMAKE_CXX_COMPILER_TARGET=$KONAN_TARGET_TRIPLE"
  "-DCMAKE_SYSROOT=$KONAN_MINGW"
  "-DCMAKE_C_FLAGS=-std=gnu17 -fno-stack-protector"
  "-DCMAKE_CXX_FLAGS=--driver-mode=g++ -fno-stack-protector"
  "-DCMAKE_AR=$llvm/llvm-ar.exe"
  "-DCMAKE_RANLIB=$build/llvm-ranlib.exe"
)

ssp="$(find "$KONAN_MINGW/lib/gcc" -name libssp.a -print -quit)"
test -n "$ssp"
cmake -S td -B td/build-host "${cmake_args[@]}" \
  -DTD_GENERATE_SOURCE_FILES=ON \
  -DTDUTILS_USE_EXTERNAL_DEPENDENCIES=OFF \
  "-DCMAKE_EXE_LINKER_FLAGS=-fuse-ld=bfd -Wl,--whole-archive,$(cygpath -m "$ssp"),--no-whole-archive"
cmake --build td/build-host --target prepare_cross_compiling --parallel

cmake -S td -B "$build" "${cmake_args[@]}" \
  -DCMAKE_SYSTEM_NAME=Windows \
  -DCMAKE_SYSTEM_PROCESSOR=x86_64 \
  -DCMAKE_TRY_COMPILE_TARGET_TYPE=STATIC_LIBRARY \
  "-DCMAKE_ARCHIVE_OUTPUT_DIRECTORY=$build/libs" \
  "-DCMAKE_C_FLAGS_RELEASE=-Oz -DNDEBUG -flto=full" \
  "-DCMAKE_CXX_FLAGS_RELEASE=-Oz -DNDEBUG -flto=full" \
  -DTD_ENABLE_PCH=ON \
  -DOPENSSL_FOUND=ON \
  "-DOPENSSL_INCLUDE_DIR=$openssl/include" \
  "-DOPENSSL_CRYPTO_LIBRARY=$openssl/libcrypto.a" \
  "-DOPENSSL_SSL_LIBRARY=$openssl/libssl.a" \
  "-DZLIB_INCLUDE_DIR=$zlib" \
  "-DZLIB_LIBRARY=$zlib/libz.a"
cmake --build "$build" --target tdjson_static --parallel

export LC_ALL=C
sed -e 's/^_//' -e 's/[[:space:]]*$//' td/tdclientjson_export_list | sort > "$build/exports"
cd "$build"
sed 's/^/--undefined=/' exports > roots
{
  echo EXPORTS
  cat exports
} > api.def

"$llvm/ld.lld" -m i386pep -shared --exclude-all-symbols \
  -Xlink=-force:unresolved -Xlink=-noentry -plugin-opt=emit-llvm --lto-O0 \
  api.def @roots libs/libtd*.a -o tdjson.bc
"$llvm/clang" --target="$KONAN_TARGET_TRIPLE" -S -emit-llvm -Xclang -disable-llvm-passes tdjson.bc -o - \
  | sed -e '/^define internal /s/ comdat / /' -e '/^@[^ ]* = internal /s/, comdat, align /, align /' \
  | "$llvm/clang" --target="$KONAN_TARGET_TRIPLE" -x ir - -c -Oz -fno-addrsig \
      -fno-function-sections -fno-data-sections -o tdjson.o

"$KONAN_MINGW/bin/nm" -g --defined-only tdjson.o | tr -d '\r' \
  | awk '$NF !~ /^\.refptr\./ {print $NF}' | sort | diff -u exports -

rm -f libtdjson.a
"$llvm/llvm-ar" qcL libtdjson.a tdjson.o "$openssl/libcrypto.a" "$openssl/libssl.a" "$zlib/libz.a"
