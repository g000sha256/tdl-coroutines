$ErrorActionPreference = "Stop"
$PSNativeCommandUseErrorActionPreference = $true

$platform = $env:TDL_WINDOWS_PLATFORM
$openssl = $env:TDL_OPENSSL_DIR
$zlib = $env:TDL_ZLIB_DIR
$build = "td/build-jvm"

# Supply the static archives directly so FindOpenSSL cannot select MSVC import libraries.
cmake -S .github/scripts/jvm -B $build -A $platform `
    "-DTD_API_JAVA_PACKAGE=$env:TD_API_JAVA_PACKAGE" `
    "-DGPERF_EXECUTABLE:FILEPATH=$env:TDL_GPERF" `
    -DOPENSSL_FOUND=ON `
    "-DOPENSSL_INCLUDE_DIR:PATH=$openssl/include" `
    "-DOPENSSL_CRYPTO_LIBRARY:FILEPATH=$openssl/lib/libcrypto.lib" `
    "-DOPENSSL_SSL_LIBRARY:FILEPATH=$openssl/lib/libssl.lib" `
    "-DZLIB_INCLUDE_DIR:PATH=$zlib/include" `
    "-DZLIB_LIBRARY:FILEPATH=$zlib/lib/libzs.lib"
cmake --build $build --target tdjni --config Release

$library = "$build/tdjsonjava.dll"
$imports = dumpbin /DEPENDENTS $library
$imports
if ($imports -match '^\s*(libcrypto|libssl|libz|zlib|z|jvm)(?:[-_.0-9][\w.-]*)?\.dll\s*$') {
    throw "Unexpected JNI library dependency"
}

$exports = dumpbin /EXPORTS $library
$symbols = @($exports -match '^\s*\d+\s+[0-9A-F]+\s+[0-9A-F]+\s+')
if ($symbols.Count -ne 1 -or $symbols[0] -cnotmatch '\sJNI_OnLoad\s*$') {
    $exports
    throw "Expected JNI_OnLoad as the only export"
}
