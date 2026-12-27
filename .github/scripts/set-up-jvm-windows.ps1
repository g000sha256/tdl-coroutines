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

"PATH=$env:PATH" >> $env:GITHUB_ENV
"INCLUDE=$env:INCLUDE" >> $env:GITHUB_ENV
"LIB=$env:LIB" >> $env:GITHUB_ENV
"LIBPATH=$env:LIBPATH" >> $env:GITHUB_ENV

"TDL_GPERF=$gperf" >> $env:GITHUB_ENV
"TDL_WINDOWS_PLATFORM=$platform" >> $env:GITHUB_ENV
"TDL_OPENSSL_TARGET=$opensslTarget" >> $env:GITHUB_ENV
"TDL_OPENSSL_DIR=$env:RUNNER_TEMP\openssl-jvm-windows-$Architecture" >> $env:GITHUB_ENV
"TDL_ZLIB_DIR=$env:RUNNER_TEMP\zlib-jvm-windows-$Architecture" >> $env:GITHUB_ENV
