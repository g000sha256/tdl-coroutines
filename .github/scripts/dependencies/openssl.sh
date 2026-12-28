#!/usr/bin/env bash

openssl_options=(no-apps no-docs no-tests no-shared no-module no-makedepend no-filenames --libdir=lib)

build_openssl() (
  local build="$1/openssl" prefix="$1/install"
  shift
  mkdir -p "$build"
  cd "$build"

  export CFLAGS="$cflags"
  perl "$sources/openssl/Configure" "$@" "${openssl_options[@]}" --prefix=/usr/local --openssldir=/etc/ssl
  make -s -j"$(getconf _NPROCESSORS_ONLN || nproc)" build_libs
  make -s install_dev "INSTALLTOP=$prefix"
  report_archives "$prefix"/lib/libcrypto.* "$prefix"/lib/libssl.*
)
