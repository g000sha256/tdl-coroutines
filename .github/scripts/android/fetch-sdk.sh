#!/usr/bin/env bash

set -euo pipefail

source "$(dirname "$0")/config.sh"

mkdir -p "$sdk_dir/cmdline-tools"
curl -fsSL --retry 3 "https://dl.google.com/android/repository/commandlinetools-$sdk_os-${TDL_ANDROID_CMDLINE_TOOLS_VERSION}_latest.zip" \
  -o "$sdk_dir/tools.zip"
unzip -q "$sdk_dir/tools.zip" -d "$sdk_dir/cmdline-tools"
mv "$sdk_dir/cmdline-tools/cmdline-tools" "$sdk_dir/cmdline-tools/latest"
rm "$sdk_dir/tools.zip"

sdkmanager="$sdk_dir/cmdline-tools/latest/bin/sdkmanager"
if [[ "$sdk_os" == win ]]; then
  sdkmanager="$sdkmanager.bat"
fi

"$sdkmanager" --sdk_root="$sdk_dir" --install \
  "ndk;$TDL_ANDROID_NDK_VERSION" "cmake;$TDL_ANDROID_CMAKE_VERSION" < <(yes)
