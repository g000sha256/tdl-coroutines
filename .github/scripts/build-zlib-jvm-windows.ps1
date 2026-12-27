$ErrorActionPreference = "Stop"
$PSNativeCommandUseErrorActionPreference = $true

$zlib = $env:TDL_ZLIB_DIR
cmake -S native-dependencies/zlib -B "$zlib\build" -A $env:TDL_WINDOWS_PLATFORM `
    "-DCMAKE_INSTALL_PREFIX:PATH=$zlib" -DCMAKE_INSTALL_LIBDIR=lib `
    -DZLIB_BUILD_SHARED=OFF -DZLIB_BUILD_TESTING=OFF
cmake --build "$zlib\build" --target install --config Release
