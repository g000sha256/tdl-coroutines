# TDL Coroutines

[![Maven Central](https://img.shields.io/maven-central/v/dev.g000sha256/tdl-coroutines?label=Maven%20Central&labelColor=171C35&color=E38E33)](https://central.sonatype.com/artifact/dev.g000sha256/tdl-coroutines)
[![TDLib](https://img.shields.io/badge/TDLib-v1.8.73-blue?labelColor=000000&color=24A1DE)](https://github.com/tdlib/td/tree/61f2c63ee8aa0020f00d1d937b3eefb47a466767)
[![KLibs](https://img.shields.io/static/v1?label=KLibs&labelColor=000000&message=tdl-coroutines&color=E627F8)](https://klibs.io/project/g000sha256/tdl-coroutines)

TDL Coroutines is a Kotlin Multiplatform client for the [Telegram Database Library (TDLib)](https://github.com/tdlib/td).
Send requests with suspending functions and receive updates through Kotlin flows.

The library includes prebuilt TDLib binaries for every supported target, so you can get started without compiling TDLib.
You can [review how the binaries were built and verify their checksums](#verify-the-prebuilt-binaries).

> [!NOTE]
> TDL Coroutines is free to use. If you find it useful, you can star the project on GitHub or help cover Git LFS
> storage costs through [GitHub Sponsors](https://github.com/sponsors/g000sha256).

## Supported platforms

Built with Kotlin 2.3.21.

| Platform      | Architectures                               | Requirements                                                                                      |
|---------------|---------------------------------------------|---------------------------------------------------------------------------------------------------|
| Android       | `armeabi-v7a`, `arm64-v8a`, `x86`, `x86_64` | `minSdk` 23, `compileSdk` 34+                                                                     |
| JVM (Linux)   | ARM64 / x64                                 | Java 11+, glibc 2.34+, `libstdc++` with `GLIBCXX_3.4.29`, `libgcc_s.so.1`, OpenSSL 3, `libz.so.1` |
| JVM (macOS)   | ARM64 / x64                                 | macOS 11, Java 11+                                                                                |
| JVM (Windows) | ARM64 / x64                                 | Windows 10 (JDK and VC++ baseline), Java 11+, Microsoft Visual C++ v14 Redistributable            |
| iOS           | ARM64 devices, ARM64 / x64 simulators       | iOS 15                                                                                            |
| tvOS          | ARM64 devices, ARM64 / x64 simulators       | tvOS 15                                                                                           |
| watchOS       | ARM64 devices                               | watchOS 26                                                                                        |
| watchOS       | ARM64_32 devices, ARM64 / x64 simulators    | watchOS 8                                                                                         |
| Linux         | ARM64 / x64                                 | glibc, `libstdc++`, `libgcc_s`                                                                    |
| macOS         | ARM64 / x64                                 | macOS 11                                                                                          |
| Windows       | x64                                         | Windows 10                                                                                        |

## Gradle setup

Add `mavenCentral()` to your dependency repositories.

```kotlin
repositories {
    mavenCentral()
}
```

Add this dependency to `commonMain.dependencies` in a Kotlin Multiplatform module or to the module's `dependencies`
block in a JVM or Android-only module. Replace `X.X.X` with the version from the Maven Central badge.

```kotlin
implementation("dev.g000sha256:tdl-coroutines:X.X.X")
```

## Usage

> [!CAUTION]
> TDLib patch releases can change the generated API. Use named arguments with generated constructors and request methods
> to keep calls clear when parameter lists change.

### Create a client

```kotlin
val client = TdlClient.create()
```

> [!IMPORTANT]
> Subscribe to the update flows you need before sending the first request. Update flows have no replay.

### Subscribe to updates

`TdlClient` provides 207 update flows and the `allUpdates` flow, which emits updates of every type for that client.

```kotlin
coroutineScope.launch(start = CoroutineStart.UNDISPATCHED) {
    client.authorizationStateUpdates.collect { update ->
        val authorizationState = update.authorizationState
        // TODO
    }
}
```

```kotlin
coroutineScope.launch(start = CoroutineStart.UNDISPATCHED) {
    client.allUpdates.collect { update ->
        when (update) {
            is UpdateAuthorizationState -> {
                val authorizationState = update.authorizationState
                // TODO
            }
            is UpdateOption -> {
                val name = update.name
                val value = update.value
                // TODO
            }
            // ...
            else -> {
                // TODO
            }
        }
    }
}
```

### Send a request

`TdlClient` provides 1147 request methods.

> [!TIP]
> Request methods suspend while waiting for a response without blocking the calling thread.

```kotlin
coroutineScope.launch {
    val result = client.getAuthorizationState()
    when (result) {
        is TdlResult.Failure -> {
            val code = result.code
            val message = result.message
            // TODO
        }
        is TdlResult.Success -> {
            val authorizationState = result.result
            // TODO
        }
    }
}
```

> [!TIP]
> You can use the `.toResult()` extension to convert `TdlResult<T>` to the standard Kotlin `Result<T>` type.

## Verify the prebuilt binaries

The [build workflow](.github/workflows/build-td.yml) compiles the TDLib revision pinned in `td`.
The [release workflow](.github/workflows/build-and-publish.yml) packages the binaries for Maven Central.

Open your [release tag](https://github.com/g000sha256/tdl-coroutines/tags) and follow the file history under
`tdl-coroutines/generated` to the pull request and commits. The SHA-256 of the native library inside the JAR, AAR or
KLIB should match both the **SHA-256 checksums** step in the build log and the `oid sha256:` value in Git LFS.
When the log lists a byte count next to the hash and file path, compare it with the `size` field in the Git LFS pointer.

For iOS ARM64, [PR #218](https://github.com/g000sha256/tdl-coroutines/pull/218) includes the
[TDLib update](https://github.com/g000sha256/tdl-coroutines/commit/8077d39137c9caf0591ff640faa377c7ee9d7ef3)
and [binary commit](https://github.com/g000sha256/tdl-coroutines/commit/82da393e9c8efb475cebb45205fbf23df239d4a8).
Download the [20.0.0 cinterop KLIB](https://repo.maven.apache.org/maven2/dev/g000sha256/tdl-coroutines-iosarm64/20.0.0/tdl-coroutines-iosarm64-20.0.0-cinterop-main.klib)
into a local clone and compare both hashes with the [build log](https://github.com/g000sha256/tdl-coroutines/actions/runs/50849995836/job/156950351270).

```bash
unzip -p tdl-coroutines-iosarm64-20.0.0-cinterop-main.klib default/targets/ios_arm64/included/libtdjson.a | shasum -a 256
git show 20.0.0:tdl-coroutines/generated/ios/arm64/libs/libtdjson.a
```
