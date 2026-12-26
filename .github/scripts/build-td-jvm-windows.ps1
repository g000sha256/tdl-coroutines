param(
    [Parameter(Mandatory)]
    [ValidateSet("arm64", "x64")]
    [string] $Architecture
)

$ErrorActionPreference = "Stop"
$PSNativeCommandUseErrorActionPreference = $true

$triplet = "$Architecture-windows"
& "$env:VCPKG_INSTALLATION_ROOT\vcpkg.exe" install "gperf:$triplet"
$gperf = "$env:VCPKG_INSTALLATION_ROOT\installed\$triplet\tools\gperf\gperf.exe"

if ($Architecture -eq "arm64") {
    $platform = "ARM64"
    $msvcArch = "arm64"
    $opensslTarget = "VC-WIN64-ARM"
} else {
    $platform = "x64"
    $msvcArch = "amd64"
    $opensslTarget = "VC-WIN64A"
    choco install nasm --yes --no-progress
    $env:PATH = "$env:ProgramFiles\NASM;$env:PATH"
}

$vswhere = "${env:ProgramFiles(x86)}\Microsoft Visual Studio\Installer\vswhere.exe"
$vs = & $vswhere -latest -products * -property installationPath
& "$vs\Common7\Tools\Launch-VsDevShell.ps1" -SkipAutomaticLocation -Arch $msvcArch -HostArch amd64

$openssl = "$env:RUNNER_TEMP\openssl-jvm-windows-$Architecture"
Push-Location native-dependencies/openssl
try {
    perl Configure $opensslTarget no-apps no-module no-shared no-tests "--prefix=$openssl" --libdir=lib
    nmake /NOLOGO install_dev
} finally {
    Pop-Location
}

$zlib = "$env:RUNNER_TEMP\zlib-jvm-windows-$Architecture"
cmake -S native-dependencies/zlib -B "$zlib\build" -A $platform `
    "-DCMAKE_INSTALL_PREFIX:PATH=$zlib" -DCMAKE_INSTALL_LIBDIR=lib `
    -DZLIB_BUILD_SHARED=OFF -DZLIB_BUILD_TESTING=OFF
cmake --build "$zlib\build" --target install --config Release

# Supply the static archives directly so FindOpenSSL cannot select MSVC import libraries.
cmake -S td -B td/build -A $platform `
    "-DCMAKE_INSTALL_PREFIX:PATH=$PWD/td/example/java/td" -DCMAKE_INSTALL_LIBDIR=lib `
    -DCMAKE_SHARED_LINKER_FLAGS=/Brepro -DTD_ENABLE_JNI=ON `
    "-DGPERF_EXECUTABLE:FILEPATH=$gperf" `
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
