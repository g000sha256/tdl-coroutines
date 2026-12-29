#!/usr/bin/env bash

set -euo pipefail

library="$TDL_BUILD_DIR/$TDL_LIBRARY"
case "$(uname -s)" in
  Darwin)
    source .github/scripts/dependencies/apple.sh
    cmake_args=("${apple_cmake_args[@]}")
    if [[ "$TDL_ARCH" != "$(uname -m)" ]]; then
      prepare_td_sources
      # Explicitly set the system to enable CMAKE_CROSSCOMPILING in TDLib.
      cmake_args+=(-DCMAKE_SYSTEM_NAME=Darwin)
    fi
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
    inspect=(readelf -d)
    symbols=(nm -D --defined-only)
    entry_point=JNI_OnLoad
    ;;
  *)
    echo "::error::Unsupported JVM host: $(uname -s)"
    exit 1
    ;;
esac

cmake -S .github/scripts/jvm -B "$TDL_BUILD_DIR" -G Ninja "${cmake_args[@]}" \
  -DCMAKE_BUILD_TYPE=Release \
  "-DTD_API_JAVA_PACKAGE=$TD_API_JAVA_PACKAGE"
cmake --build "$TDL_BUILD_DIR" --target tdjni

imports="$("${inspect[@]}" "$library")"
echo "$imports"
if grep -Eq 'lib(crypto|ssl|z|jvm|stdc\+\+|gcc_s)\.' <<< "$imports"; then
  echo "::error::Unexpected JNI library dependency"
  exit 1
fi

"${symbols[@]}" "$library" | awk '{print $NF}' | diff -u <(echo "$entry_point") -
