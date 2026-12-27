#!/usr/bin/env bash

set -euo pipefail

openssl_dir="${1:?OpenSSL install directory is required}"
zlib_dir="${2:?zlib install directory is required}"
build=td/build-jvm
case "$(uname -s)" in
  Darwin)
    architecture="${3:?macOS architecture is required}"
    cmake_args=(
      "-DCMAKE_OSX_ARCHITECTURES=$architecture"
      "-DCMAKE_OSX_DEPLOYMENT_TARGET=$TDL_DEPLOYMENT_TARGET"
    )
    library="$build/libtdjsonjava.dylib"
    inspect=(otool -L)
    symbols=(nm -gU)
    entry_point=_JNI_OnLoad
    ;;
  Linux)
    cmake_args=(
      -DCMAKE_C_COMPILER=clang
      -DCMAKE_CXX_COMPILER=clang++
      "-DCMAKE_AR=$(command -v llvm-ar)"
      "-DCMAKE_RANLIB=$(command -v llvm-ranlib)"
    )
    export CMAKE_BUILD_PARALLEL_LEVEL="$(nproc)"
    library="$build/libtdjsonjava.so"
    inspect=(readelf -d)
    symbols=(nm -D --defined-only)
    entry_point=JNI_OnLoad
    ;;
  *)
    echo "::error::Unsupported JVM host: $(uname -s)"
    exit 1
    ;;
esac

cmake -S .github/scripts/jvm -B "$build" -G Ninja "${cmake_args[@]}" \
  -DCMAKE_BUILD_TYPE=Release \
  "-DTD_API_JAVA_PACKAGE=$TD_API_JAVA_PACKAGE" \
  -DOPENSSL_FOUND=ON \
  "-DOPENSSL_INCLUDE_DIR=$openssl_dir/include" \
  "-DOPENSSL_CRYPTO_LIBRARY=$openssl_dir/lib/libcrypto.a" \
  "-DOPENSSL_SSL_LIBRARY=$openssl_dir/lib/libssl.a" \
  "-DZLIB_INCLUDE_DIR=$zlib_dir/include" \
  "-DZLIB_LIBRARY=$zlib_dir/lib/libz.a"
cmake --build "$build" --target tdjni

imports="$("${inspect[@]}" "$library")"
echo "$imports"
if grep -Eq 'lib(crypto|ssl|z|jvm|stdc\+\+|gcc_s)\.' <<< "$imports"; then
  echo "::error::Unexpected JNI library dependency"
  exit 1
fi

"${symbols[@]}" "$library" | awk '{print $NF}' | diff -u <(echo "$entry_point") -
