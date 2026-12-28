#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/prelink/inputs.sh

prepare_inputs libz.a
case "$TDL_SDK" in
  macosx)           platform=macos ;;
  iphoneos)         platform=ios ;;
  iphonesimulator)  platform=ios-simulator ;;
  appletvos)        platform=tvos ;;
  appletvsimulator) platform=tvos-simulator ;;
  watchos)          platform=watchos ;;
  watchsimulator)   platform=watchos-simulator ;;
  *) echo "::error::Unsupported Apple SDK: $TDL_SDK"; exit 1 ;;
esac

sed 's/[[:space:]]*$//' "$exports" | sort > exports
roots=()
while IFS= read -r symbol; do
  roots+=(-u "$symbol")
done < exports

xcrun ld -r -arch "$TDL_ARCH" \
  -platform_version "$platform" "$TDL_DEPLOYMENT_TARGET" "$(xcrun --sdk "$TDL_SDK" --show-sdk-version)" \
  -syslibroot "$(xcrun --sdk "$TDL_SDK" --show-sdk-path)" \
  -exported_symbols_list exports "${roots[@]}" \
  "${inputs[@]}" -o tdjson.full.o
xcrun strip -x -S tdjson.full.o -o tdjson.o
xcrun nm -gUm tdjson.o | awk '!/ private external / {print $NF}' | sort | diff -u exports -
xcrun libtool -static -o libtdjson.a tdjson.o
python3 "$scripts/normalize-apple-archive.py" libtdjson.a
