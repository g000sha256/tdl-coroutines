#!/usr/bin/env bash

set -euo pipefail

source .github/scripts/dependencies/windows.sh
source .github/scripts/dependencies/openssl.sh

set_up_msvc

build="$root/openssl"
prefix="$root/install"
mkdir -p "$build"
cd "$build"

export CFLAGS="$cflags" MSYS2_ARG_CONV_EXCL='*' MSYS2_ENV_CONV_EXCL=CFLAGS
"$(cygpath -u "$TDL_PERL")" "$(cygpath -m "$sources/openssl/Configure")" \
  "$TDL_OPENSSL_TARGET" "${openssl_options[@]}" --prefix=C:/OpenSSL
nmake /NOLOGO install_dev "INSTALLTOP=$(cygpath -w "$prefix")"
report_archives "$prefix"/lib/libcrypto.* "$prefix"/lib/libssl.*
