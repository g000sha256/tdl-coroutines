#!/usr/bin/env bash

set -euo pipefail

architecture="${1:?Linux architecture is required}"
read -r -a cmake_args <<< "${2:?CMake arguments are required}"
deps="${3:?Dependencies directory is required}"

build="$PWD/td/build-linux-$architecture"
llvm="$KONAN_LLVM_HOME/bin"
compiler="$PWD/.github/scripts/konan-compiler-linux.sh"
release_flags="-Oz -DNDEBUG -flto=full -fno-asynchronous-unwind-tables -fno-unwind-tables"

cmake -S td -B td/build-host \
  -G Ninja \
  -DCMAKE_BUILD_TYPE=Release \
  -DTD_GENERATE_SOURCE_FILES=ON \
  -DBUILD_TESTING=OFF
cmake --build td/build-host --target prepare_cross_compiling --parallel

mkdir -p "$build"
ln -sf "$llvm/llvm-ar" "$build/llvm-ranlib"
cmake -S td -B "$build" \
  -G Ninja \
  -DCMAKE_BUILD_TYPE=Release \
  "${cmake_args[@]}" \
  "-DCMAKE_ARCHIVE_OUTPUT_DIRECTORY=$build/libs" \
  "-DCMAKE_C_COMPILER=$compiler;clang" \
  "-DCMAKE_CXX_COMPILER=$compiler;clang++" \
  "-DCMAKE_AR=$llvm/llvm-ar" \
  "-DCMAKE_RANLIB=$build/llvm-ranlib" \
  "-DCMAKE_C_FLAGS_RELEASE=$release_flags" \
  "-DCMAKE_CXX_FLAGS_RELEASE=$release_flags" \
  -DTD_ENABLE_PCH=ON \
  "-DOPENSSL_INCLUDE_DIR=$deps/include" \
  "-DOPENSSL_SSL_LIBRARY=$deps/lib/libssl.a" \
  "-DOPENSSL_CRYPTO_LIBRARY=$deps/lib/libcrypto.a" \
  -DOPENSSL_USE_STATIC_LIBS=ON \
  "-DZLIB_INCLUDE_DIR=$deps/include" \
  "-DZLIB_LIBRARY=$deps/lib/libz.a" \
  -DBUILD_TESTING=OFF
cmake --build "$build" --target tdjson_static --parallel

export LC_ALL=C
sed 's/^_//' td/tdclientjson_export_list | sort > "$build/exports"
sed 's/^/--undefined=/' "$build/exports" > "$build/roots"
{
  echo '{ global:'
  sed 's/$/;/' "$build/exports"
  echo 'local: *; };'
} > "$build/exports.map"

"$llvm/ld.lld" -shared --lto-O0 --lto-emit-llvm \
  --version-script="$build/exports.map" @"$build/roots" \
  "$build/libs"/libtd*.a -o "$build/tdjson.bc"
"$llvm/clang" --target="$KONAN_TARGET_TRIPLE" -c -Oz -fPIC \
  -fno-addrsig -fno-unique-section-names -fno-function-sections -fno-data-sections \
  "$build/tdjson.bc" -o "$build/tdjson.full.o"
"$llvm/ld.lld" -r -x -S --force-group-allocation "$build/tdjson.full.o" -o "$build/tdjson.o"

"$KONAN_TOOLCHAIN/$KONAN_TARGET_TRIPLE/bin/nm" -g --defined-only "$build/tdjson.o" \
  | awk '{print $NF}' | sort | diff -u "$build/exports" -

rm -f "$build/libtdjson.a"
"$llvm/llvm-ar" qcL "$build/libtdjson.a" \
  "$build/tdjson.o" "$deps/lib/libcrypto.a" "$deps/lib/libssl.a" "$deps/lib/libz.a"
