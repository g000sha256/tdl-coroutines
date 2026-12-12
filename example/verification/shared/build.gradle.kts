plugins {
    alias(notation = catalog.plugins.android.kotlin.multiplatform.library)
    alias(notation = catalog.plugins.jetBrains.kotlin.multiplatform)
}

private val packageName = "dev.g000sha256.tdl.example.verification.shared"

kotlin {
    explicitApi()
    jvmToolchain(jdkVersion = 11)

    compilerOptions {
        allWarningsAsErrors = true

        freeCompilerArgs.add("-opt-in=kotlinx.coroutines.FlowPreview")
    }

    android {
        buildToolsVersion = "37.0.0"
        compileSdk = 37
        minSdk = 23
        namespace = packageName

        compilerOptions {
            moduleName = packageName
        }
    }

    jvm {
        compilerOptions {
            moduleName = packageName
        }
    }

    iosArm64()
    iosSimulatorArm64()
    iosX64()

    linuxArm64()
    linuxX64()

    macosArm64()
    macosX64()

    mingwX64()

    tvosArm64()
    tvosSimulatorArm64()
    tvosX64()

    watchosArm64()
    watchosDeviceArm64()
    watchosSimulatorArm64()
    watchosX64()

    sourceSets {
        commonMain {
            dependencies {
                implementation(dependencyNotation = catalog.libraries.jetBrains.coroutines.core)

                implementation(
                    dependencyNotation = project(path = ":tdl-coroutines"),
                )
            }
        }
    }
}
