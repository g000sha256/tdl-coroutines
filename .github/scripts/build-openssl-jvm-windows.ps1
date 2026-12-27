$ErrorActionPreference = "Stop"
$PSNativeCommandUseErrorActionPreference = $true

Set-Location native-dependencies/openssl
perl Configure $env:TDL_OPENSSL_TARGET no-apps no-module no-shared no-tests "--prefix=$env:TDL_OPENSSL_DIR" --libdir=lib
nmake /NOLOGO install_dev
