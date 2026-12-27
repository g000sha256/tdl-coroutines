$ErrorActionPreference = "Stop"
$PSNativeCommandUseErrorActionPreference = $true

$platform = $env:TDL_WINDOWS_PLATFORM
$openssl = $env:TDL_OPENSSL_DIR
$zlib = $env:TDL_ZLIB_DIR

# Supply the static archives directly so FindOpenSSL cannot select MSVC import libraries.
cmake -S td -B td/build -A $platform `
    "-DCMAKE_INSTALL_PREFIX:PATH=$PWD/td/example/java/td" -DCMAKE_INSTALL_LIBDIR=lib `
    -DCMAKE_SHARED_LINKER_FLAGS=/Brepro -DTD_ENABLE_JNI=ON `
    "-DGPERF_EXECUTABLE:FILEPATH=$env:TDL_GPERF" `
    -DOPENSSL_FOUND=ON `
    "-DOPENSSL_INCLUDE_DIR:PATH=$openssl/include" `
    "-DOPENSSL_CRYPTO_LIBRARY:FILEPATH=$openssl/lib/libcrypto.lib" `
    "-DOPENSSL_SSL_LIBRARY:FILEPATH=$openssl/lib/libssl.lib" `
    "-DZLIB_INCLUDE_DIR:PATH=$zlib/include" `
    "-DZLIB_LIBRARY:FILEPATH=$zlib/lib/libzs.lib"
cmake --build td/build --target install --config Release

cmake -S td/example/java -B td/example/java/build -A $platform `
    "-DCMAKE_INSTALL_PREFIX:PATH=$PWD/td/tdlib" `
    "-DTd_DIR:PATH=$PWD/td/example/java/td/lib/cmake/Td" `
    -DCMAKE_SHARED_LINKER_FLAGS=/Brepro -DTD_JSON_JAVA=ON
cmake --build td/example/java/build --target install --config Release

$imports = dumpbin /DEPENDENTS td/tdlib/bin/tdjsonjava.dll
$imports
if ($imports -match '^\s*(libcrypto|libssl|libz|zlib|z)(?:[-_.0-9][\w.-]*)?\.dll\s*$') {
    throw "The JNI library dynamically links to OpenSSL or zlib"
}
