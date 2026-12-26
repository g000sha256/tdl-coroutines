#!/usr/bin/env bash

set -euo pipefail

openssl_dir="${1:?OpenSSL install directory is required}"
zlib_dir="${2:?zlib install directory is required}"
cmake_args=(-DCMAKE_BUILD_TYPE=Release)
case "$(uname -s)" in
  Darwin)
    architecture="${3:?macOS architecture is required}"
    cmake_args+=(
      "-DCMAKE_OSX_ARCHITECTURES=$architecture"
      "-DCMAKE_OSX_DEPLOYMENT_TARGET=$TDL_DEPLOYMENT_TARGET"
    )
    linker_flags="-Wl,-exported_symbol,_JNI_OnLoad,-dead_strip"
    inspect=(otool -L td/tdlib/bin/libtdjsonjava.dylib)
    ;;
  Linux)
    linker_flags="-Wl,--exclude-libs,ALL,--gc-sections"
    inspect=(readelf -d td/tdlib/bin/libtdjsonjava.so)
    ;;
  *)
    echo "::error::Unsupported JVM host: $(uname -s)"
    exit 1
    ;;
esac

cmake -S td -B td/build "${cmake_args[@]}" \
  "-DCMAKE_INSTALL_PREFIX=$PWD/td/example/java/td" \
  -DCMAKE_INSTALL_LIBDIR=lib \
  -DTD_ENABLE_JNI=ON \
  -DOPENSSL_USE_STATIC_LIBS=ON \
  "-DOPENSSL_INCLUDE_DIR=$openssl_dir/include" \
  "-DOPENSSL_CRYPTO_LIBRARY=$openssl_dir/lib/libcrypto.a" \
  "-DOPENSSL_SSL_LIBRARY=$openssl_dir/lib/libssl.a" \
  "-DZLIB_INCLUDE_DIR=$zlib_dir/include" \
  "-DZLIB_LIBRARY=$zlib_dir/lib/libz.a"
cmake --build td/build --target install

cmake -S td/example/java -B td/example/java/build "${cmake_args[@]}" \
  "-DCMAKE_INSTALL_PREFIX=$PWD/td/tdlib" \
  "-DTd_DIR=$PWD/td/example/java/td/lib/cmake/Td" \
  -DTD_JSON_JAVA=ON \
  "-DCMAKE_SHARED_LINKER_FLAGS=$linker_flags"
cmake --build td/example/java/build --target install

imports="$("${inspect[@]}")"
echo "$imports"
if grep -Eq 'lib(crypto|ssl|z)\.' <<< "$imports"; then
  echo "::error::The JNI library dynamically links to OpenSSL or zlib"
  exit 1
fi
