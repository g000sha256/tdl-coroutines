#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/windows.sh

cmake -S td -B td/build-host -G Ninja -DCMAKE_BUILD_TYPE=Release \
  -DTD_GENERATE_SOURCE_FILES=ON -DBUILD_TESTING=OFF
cmake --build td/build-host --target prepare_cross_compiling --parallel

set_up_mingw
build="$PWD/$TDL_BUILD_DIR"
prefix="$PWD"
if command -v cygpath >/dev/null; then
  prefix="$(cygpath -m "$PWD")"
fi
release="-Oz -DNDEBUG -flto=full $frame_pointer -ffile-prefix-map=$prefix=."

if [[ -n "${TDL_LLVM_MINGW:-}" ]]; then
  source_dir=.github/scripts/jvm
  target=tdjni
  target_args+=("-DTD_API_JAVA_PACKAGE=$TD_API_JAVA_PACKAGE")
else
  source_dir=td
  target=tdjson_static
  target_args+=(
    "-DCMAKE_ARCHIVE_OUTPUT_DIRECTORY=$build/libs"
    "-DCMAKE_PROJECT_TDLib_INCLUDE=$scripts/td-dependencies.cmake"
  )
fi

cmake -S "$source_dir" -B "$build" "${target_args[@]}" \
  "-DCMAKE_CXX_COMPILER=$cxx" \
  -DCMAKE_BUILD_TYPE=Release -DBUILD_TESTING=OFF -DTD_ENABLE_PCH=ON \
  "-DCMAKE_C_FLAGS_RELEASE=$release" "-DCMAKE_CXX_FLAGS_RELEASE=$release"
cmake --build "$build" --target "$target" --parallel

if [[ "$target" == tdjni ]]; then
  library="$build/$TDL_LIBRARY"
  "$llvm/llvm-readobj" --file-headers "$library" | tr -d '\r' | grep -Fx "Arch: $cpu"
  "$llvm/llvm-readobj" --coff-exports "$library" | tr -d '\r' | awk '$1 == "Name:" {print $2}' | diff -u <(echo JNI_OnLoad) -
  "$llvm/llvm-readobj" --coff-imports "$library" | tr -d '\r' | awk '$1 == "Name:" {print $2}' | sort -u > "$build/imports"
  test -s "$build/imports"
  cat "$build/imports"
  if grep -Eiv '^(advapi32|bcrypt|crypt32|kernel32|mswsock|normaliz|psapi|user32|ws2_32|api-ms-win-crt-[a-z0-9-]+)\.dll$' "$build/imports"; then
    echo "::error::Unexpected JNI library dependency"
    exit 1
  fi
fi
