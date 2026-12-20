#!/usr/bin/env bash

set -euo pipefail

sdk="${1:?Apple SDK is required}"
architecture="${2:?Architecture is required}"
deployment_target="${3:?Deployment target is required}"
target="${4:?Generated target directory is required}"
openssl_dir="${5:?OpenSSL install directory is required}"
zlib_dir="${6:?Zlib install directory is required}"

case "$sdk" in
  macosx)           platform=macos ;;
  iphoneos)         platform=ios;               ios_platform=OS ;;
  iphonesimulator)  platform=ios-simulator;     ios_platform=SIMULATOR ;;
  appletvos)        platform=tvos;              ios_platform=TVOS ;;
  appletvsimulator) platform=tvos-simulator;    ios_platform=TVSIMULATOR ;;
  watchos)          platform=watchos;           ios_platform=WATCHOS ;;
  watchsimulator)   platform=watchos-simulator; ios_platform=WATCHSIMULATOR ;;
  *) echo "Unsupported Apple SDK: $sdk" >&2; exit 1 ;;
esac

build="$PWD/td/build-apple/$sdk-$architecture"
destination="tdl-coroutines/generated/$target"

cmake -S td -B td/build -DTD_GENERATE_SOURCE_FILES=ON
cmake --build td/build --target prepare_cross_compiling

if [[ "$sdk" == macosx ]]; then
  platform_args=(-DCMAKE_SYSTEM_NAME=Darwin "-DCMAKE_OSX_DEPLOYMENT_TARGET=$deployment_target")
else
  platform_args=(
    "-DCMAKE_TOOLCHAIN_FILE=$PWD/td/CMake/iOS.cmake"
    "-DIOS_PLATFORM=$ios_platform"
    "-DIOS_DEPLOYMENT_TARGET=$deployment_target"
  )
fi

export ZERO_AR_DATE=1
cmake -S td -B "$build/td" \
  "${platform_args[@]}" \
  "-DCMAKE_OSX_ARCHITECTURES=$architecture" \
  "-DCMAKE_ARCHIVE_OUTPUT_DIRECTORY=$build/libs" \
  -DCMAKE_BUILD_TYPE=Release \
  "-DCMAKE_C_FLAGS_RELEASE=-Oz -DNDEBUG -flto=thin" \
  "-DCMAKE_CXX_FLAGS_RELEASE=-Oz -DNDEBUG -flto=thin" \
  -DTD_ENABLE_PCH=ON \
  -DOPENSSL_FOUND=ON \
  "-DOPENSSL_INCLUDE_DIR=$openssl_dir/include" \
  "-DOPENSSL_CRYPTO_LIBRARY=$openssl_dir/lib/libcrypto.a" \
  "-DOPENSSL_SSL_LIBRARY=$openssl_dir/lib/libssl.a" \
  "-DZLIB_INCLUDE_DIR=$zlib_dir/include" \
  "-DZLIB_LIBRARY=$zlib_dir/lib/libz.a"
cmake --build "$build/td" --target tdjson_static

exports=td/tdclientjson_export_list
roots=()
while IFS= read -r symbol; do
  roots+=(-u "$symbol")
done < "$exports"

xcrun ld -r -arch "$architecture" \
  -platform_version "$platform" "$deployment_target" "$(xcrun --sdk "$sdk" --show-sdk-version)" \
  -syslibroot "$(xcrun --sdk "$sdk" --show-sdk-path)" \
  -exported_symbols_list "$exports" "${roots[@]}" \
  "$build/libs"/libtd*.a -o "$build/tdjson.full.o"
xcrun strip -x -S "$build/tdjson.full.o" -o "$build/tdjson.o"
xcrun nm -gU "$build/tdjson.o" | awk '{print $NF}' | sort > "$build/exports"
sort "$exports" | diff -u - "$build/exports"

xcrun libtool -static -no_warning_for_no_symbols -o "$build/libtdjson.a" \
  "$build/tdjson.o" "$openssl_dir/lib/libcrypto.a" "$openssl_dir/lib/libssl.a" "$zlib_dir/lib/libz.a"

mkdir -p "$destination/include/td/telegram" "$destination/libs"
cp "$build/td/td/telegram/tdjson_export.h" "$destination/include/td/telegram/"
rm -f "$destination/libs/"*.a
cp "$build/libtdjson.a" "$destination/libs/"
