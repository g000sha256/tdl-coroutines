# TDL Coroutines

[![Maven Central](https://img.shields.io/maven-central/v/dev.g000sha256/tdl-coroutines?label=Maven%20Central&labelColor=171C35&color=E38E33)](https://central.sonatype.com/artifact/dev.g000sha256/tdl-coroutines)
[![TDLib](https://img.shields.io/badge/TDLib-v1.8.71-blue?labelColor=000000&color=24A1DE)](https://github.com/tdlib/td/tree/f10611ee1f03f91ddae8185483a1ccfd3d664668)
[![KLibs](https://img.shields.io/static/v1?label=KLibs&labelColor=000000&message=tdl-coroutines&color=E627F8)](https://klibs.io/project/g000sha256/tdl-coroutines)

TDL Coroutines is a Kotlin Multiplatform library that provides a coroutine-based client for the
Telegram Database Library ([TDLib](https://github.com/tdlib/td)). It simplifies sending requests and handling updates, making
TDLib integration more straightforward and idiomatic for Kotlin Multiplatform projects.

> [!NOTE]
> TDL Coroutines is free to use and ships with prebuilt TDLib binaries to make getting started easier. Those binaries
> take up a lot of space in Git LFS, so the project pays for extra storage.
>
> If you've found the library useful, a star on GitHub is a simple way to support it. You can also help cover storage
> costs with a donation through [GitHub Sponsors](https://github.com/sponsors/g000sha256). Thanks for using TDL Coroutines!

## Supported platforms

Built with Kotlin 2.3.21.

| Platform | Architectures                                                 | Requirements                                                                                                                                                                                                      |
|----------|---------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Android  | `armeabi-v7a`, `arm64-v8a`<br>`x86`, `x86_64`                 | `minSdk` 23, `compileSdk` 34+                                                                                                                                                                                     |
| JVM      | ARM64 / x64 Linux<br>ARM64 / x64 macOS<br>ARM64 / x64 Windows | Java 11+, glibc 2.34+, `libstdc++` with `GLIBCXX_3.4.29`, `libgcc_s.so.1`, OpenSSL 3, `libz.so.1`<br>macOS 11, Java 11+<br>Windows 10 (JDK and VC++ baseline), Java 11+, Microsoft Visual C++ v14 Redistributable |
| iOS      | ARM64 devices<br>ARM64 / x64 simulators                       | iOS 15                                                                                                                                                                                                            |
| tvOS     | ARM64 devices<br>ARM64 / x64 simulators                       | tvOS 15<br>tvOS 15                                                                                                                                                                                                |
| watchOS  | ARM64 devices<br>ARM64_32 devices<br>ARM64 / x64 simulators   | watchOS 26<br>watchOS 8<br>watchOS 8                                                                                                                                                                              |
| Linux    | ARM64 / x64                                                   | glibc, `libstdc++`, `libgcc_s`                                                                                                                                                                                    |
| macOS    | ARM64 / x64                                                   | macOS 11                                                                                                                                                                                                          |
| Windows  | x64                                                           | Windows 10                                                                                                                                                                                                        |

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

`TdlClient` provides 202 update flows and the `allUpdates` flow, which emits updates of every type for that client.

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

`TdlClient` provides 1114 request methods.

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

## License

The original TDL Coroutines code is licensed under the [Apache License 2.0](LICENSE.txt).
TDLib, its API documentation and the included native dependencies retain their
respective licenses. See [THIRD_PARTY_NOTICES.txt](THIRD_PARTY_NOTICES.txt) and
[licenses](licenses) for the complete notices and license texts.

Published JAR, AAR and KLIB archives include this material under
`META-INF/tdl-coroutines/`. JVM and Android Java resources also carry the bundle
so applications can retain it when packaging the library. Frameworks include it
under `Resources/META-INF/tdl-coroutines/`. Preserve the applicable licenses and
notices when redistributing the library or its included dependencies.
