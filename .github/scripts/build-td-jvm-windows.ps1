$ErrorActionPreference = "Stop"
$PSNativeCommandUseErrorActionPreference = $true

$platform = $env:TDL_WINDOWS_PLATFORM

cmake -S .github/scripts/jvm -B $env:TDL_BUILD_DIR -A $platform `
    "-DTD_API_JAVA_PACKAGE=$env:TD_API_JAVA_PACKAGE" `
    "-DGPERF_EXECUTABLE:FILEPATH=$env:TDL_GPERF"
cmake --build $env:TDL_BUILD_DIR --target tdjni --config Release

$library = "$env:TDL_BUILD_DIR/$env:TDL_LIBRARY"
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
