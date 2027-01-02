import org.jetbrains.kotlin.gradle.dsl.AbstractKotlinNativeBinaryContainer
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSet
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeCompilation
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinOnlyTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinTargetWithBinaries

group = "dev.g000sha256"
version = "21.0.0"

plugins {
    alias(notation = catalog.plugins.android.kotlin.multiplatform.library)
    alias(notation = catalog.plugins.g000sha256.sonatypeMavenCentral)
    alias(notation = catalog.plugins.jetBrains.dokka)
    alias(notation = catalog.plugins.jetBrains.kotlin.multiplatform)
}

private val packageName = "dev.g000sha256.tdl"

private val licensesRelativePath = "META-INF/tdl-coroutines"

private val licensesFileTree = fileTree(baseDir = rootDir) {
    include("LICENSE", "THIRD_PARTY_NOTICES.md", "licenses/*.txt")
}

tasks
    .withType<Zip>()
    .configureEach {
        if (name == "allMetadataJar" || name.endsWith(suffix = "MetadataElements")) {
            return@configureEach
        }

        from(licensesFileTree) {
            into(licensesRelativePath)
        }
    }

kotlin {
    explicitApi()
    jvmToolchain(jdkVersion = 11)
    withSourcesJar(publish = true)

    @Suppress("OPT_IN_USAGE_ERROR")
    abiValidation {
        enabled.set(true)

        klib {
            enabled.set(true)
        }
    }

    compilerOptions {
        allWarningsAsErrors = true

        freeCompilerArgs.add("-opt-in=kotlin.concurrent.atomics.ExperimentalAtomicApi")
        freeCompilerArgs.add("-opt-in=kotlinx.coroutines.DelicateCoroutinesApi")
        freeCompilerArgs.add("-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi")
    }

    targets
        .withType<KotlinNativeTarget>()
        .configureEach {
            compilerOptions {
                freeCompilerArgs.add("-opt-in=kotlinx.cinterop.ExperimentalForeignApi")
            }
        }

    android {
        buildToolsVersion = "37.0.0"
        minSdk = 23
        namespace = packageName

        @Suppress("GradleDependency")
        compileSdk = 34

        compilerOptions {
            moduleName = packageName

            // Use StringBuilder for compatibility with the Android 34 R8 boot classpath.
            freeCompilerArgs.add("-Xstring-concat=inline")
        }

        @Suppress("UnstableApiUsage")
        optimization {
            minify = true

            keepRules.apply {
                file(file = "proguard-consumer.pro")
                file(file = "proguard.pro")
            }

            consumerKeepRules.apply {
                publish = true
                file(file = "proguard-consumer.pro")
            }
        }
    }

    jvm {
        compilerOptions {
            moduleName = packageName
        }
    }

    iosArm64 {
        configureBinaries()
        configureCompilations(platform = "ios/arm64")
    }

    iosSimulatorArm64 {
        configureBinaries()
        configureCompilations(platform = "ios/arm64Simulator")
    }

    iosX64 {
        configureBinaries()
        configureCompilations(platform = "ios/x64Simulator")
    }

    linuxArm64 {
        configureCompilations(platform = "linux/arm64")
    }

    linuxX64 {
        configureCompilations(platform = "linux/x64")
    }

    macosArm64 {
        configureBinaries()
        configureCompilations(platform = "macos/arm64")
    }

    @Suppress("DEPRECATION")
    macosX64 {
        configureBinaries()
        configureCompilations(platform = "macos/x64")
    }

    mingwX64 {
        configureCompilations(platform = "windows/x64")
    }

    tvosArm64 {
        configureBinaries()
        configureCompilations(platform = "tvos/arm64")
    }

    tvosSimulatorArm64 {
        configureBinaries()
        configureCompilations(platform = "tvos/arm64Simulator")
    }

    @Suppress("DEPRECATION")
    tvosX64 {
        configureBinaries()
        configureCompilations(platform = "tvos/x64Simulator")
    }

    watchosArm64 {
        configureBinaries()
        configureCompilations(platform = "watchos/arm64_32")
    }

    watchosDeviceArm64 {
        configureBinaries()
        configureCompilations(platform = "watchos/arm64")
    }

    watchosSimulatorArm64 {
        configureBinaries()
        configureCompilations(platform = "watchos/arm64Simulator")
    }

    @Suppress("DEPRECATION")
    watchosX64 {
        configureBinaries()
        configureCompilations(platform = "watchos/x64Simulator")
    }

    sourceSets {
        commonMain {
            kotlin.srcDirs("src/commonMainGenerated/kotlin")

            dependencies {
                api(dependencyNotation = catalog.libraries.jetBrains.coroutines.core)

                implementation(dependencyNotation = catalog.libraries.jetBrains.kotlinSerialization.core)
                implementation(dependencyNotation = catalog.libraries.jetBrains.kotlinSerialization.json)
            }
        }

        jvmMain {
            resources.srcDirs("generated/jvm")
        }

        iosArm64Main {
            configureNativeKotlin()
        }

        iosSimulatorArm64Main {
            configureNativeKotlin()
        }

        iosX64Main {
            configureNativeKotlin()
        }

        linuxArm64Main {
            configureNativeKotlin()
        }

        linuxX64Main {
            configureNativeKotlin()
        }

        macosArm64Main {
            configureNativeKotlin()
        }

        macosX64Main {
            configureNativeKotlin()
        }

        mingwX64Main {
            configureNativeKotlin()
        }

        tvosArm64Main {
            configureNativeKotlin()
        }

        tvosSimulatorArm64Main {
            configureNativeKotlin()
        }

        tvosX64Main {
            configureNativeKotlin()
        }

        watchosArm64Main {
            configureNativeKotlin()
        }

        watchosDeviceArm64Main {
            configureNativeKotlin()
        }

        watchosSimulatorArm64Main {
            configureNativeKotlin()
        }

        watchosX64Main {
            configureNativeKotlin()
        }
    }
}

androidComponents {
    onVariants { variant ->
        variant.sources.jniLibs?.addStaticSourceDirectory(srcDir = "generated/android")
    }
}

val dokkaGeneratePublicationHtmlTaskProvider = tasks.named<Task>(name = "dokkaGeneratePublicationHtml")

val dokkaJavaDocJarTaskProvider = tasks.register<Jar>(name = "dokkaJavaDocJar") {
    description = "Packages the HTML documentation generated by Dokka into a Javadoc JAR"
    group = "documentation"

    archiveClassifier = "javadoc"

    from(dokkaGeneratePublicationHtmlTaskProvider)
}

dokka {
    dokkaSourceSets.configureEach {
        if (name != "commonMain") {
            suppress.set(true)
        }
    }
}

publishing {
    publications {
        withType<MavenPublication> {
            artifact(dokkaJavaDocJarTaskProvider)

            pom {
                name = "TDLib Kotlin Coroutines client"
                description = "This library provides a Kotlin Coroutines client for the Telegram Database Library (TDLib)"
                url = "https://github.com/g000sha256/tdl-coroutines"
                inceptionYear = "2025"

                licenses {
                    license {
                        name = "Apache License 2.0"
                        url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                    }
                }

                developers {
                    developer {
                        id = "g000sha256"
                        name = "Georgii Ippolitov"
                        email = "github@g000sha256.dev"
                        url = "https://github.com/g000sha256"
                    }
                }

                scm {
                    connection = "scm:git:https://github.com/g000sha256/tdl-coroutines.git"
                    developerConnection = "scm:git:ssh://git@github.com/g000sha256/tdl-coroutines.git"
                    url = "https://github.com/g000sha256/tdl-coroutines"
                }

                issueManagement {
                    system = "GitHub Issues"
                    url = "https://github.com/g000sha256/tdl-coroutines/issues"
                }
            }
        }
    }
}

val rootPublicationTaskName = "publishKotlinMultiplatformPublicationToSonatypeMavenCentralRepository"

val platformPublicationTasks = tasks
    .withType<PublishToMavenRepository>()
    .matching { task ->
        return@matching task.name != rootPublicationTaskName && task.name.endsWith(suffix = "PublicationToSonatypeMavenCentralRepository")
    }

tasks
    .withType<PublishToMavenRepository>()
    .matching { task -> task.name == rootPublicationTaskName }
    .configureEach { mustRunAfter(platformPublicationTasks) }

signing {
    sign(publishing.publications)
}

tasks.withType<Sign> {
    val path = "signatures/$name"
    signatureType = CustomSignatureType(path = path, signatureType = signatureType)
}

@Suppress("DELEGATED_MEMBER_HIDES_SUPERTYPE_OVERRIDE")
class CustomSignatureType(
    private val path: String,
    signatureType: SignatureType,
) : AbstractSignatureType(), SignatureType by signatureType {

    override fun fileFor(toSign: File): File {
        val original = super.fileFor(toSign)
        return layout
            .buildDirectory
            .dir(path)
            .get()
            .file(original.name)
            .asFile
    }

    override fun sign(signatory: Signatory, toSign: File): File {
        return super.sign(signatory, toSign)
    }

}

private fun KotlinOnlyTarget<KotlinNativeCompilation>.configureCompilations(platform: String) {
    compilations.getByName("main") {
        cinterops {
            register("main") {
                val configName = platform.extractConfigName()
                definitionFile = file("cinterop/$configName")

                includeDirs("cinterop/include", "generated/$platform/include")

                val libsFile = file("generated/$platform/libs")
                extraOpts("-libraryPath", libsFile.absolutePath)

                tasks.named<Task>(name = interopProcessingTaskName) {
                    libsFile
                        .resolve(relative = "libtdjson.a")
                        .let { file -> inputs.file(file) }
                        .withPathSensitivity(PathSensitivity.RELATIVE)
                }
            }
        }
    }
}

private fun String.extractConfigName(): String {
    return when {
        startsWith(prefix = "ios") || startsWith(prefix = "mac") || startsWith(prefix = "tvos") || startsWith(prefix = "watchos") -> "config-apple.def"
        startsWith(prefix = "linux") -> "config-linux.def"
        startsWith(prefix = "windows") -> "config-windows.def"
        else -> error(message = "Unknown platform")
    }
}

private fun KotlinTargetWithBinaries<*, AbstractKotlinNativeBinaryContainer>.configureBinaries() {
    binaries {
        framework {
            baseName = "TDLCoroutines"
            isStatic = true
            binaryOption(name = "bundleId", value = packageName)

            val frameworkLicensesDirectoryProvider = linkTaskProvider
                .flatMap { linkTask -> linkTask.outputFile }
                .map { frameworkDirectory -> frameworkDirectory.resolve(relative = "Resources/$licensesRelativePath") }

            val syncLicensesTaskProvider = tasks.register<Sync>(name = "${linkTaskName}Licenses") {
                description = "Copies licenses and third-party notices into the Apple framework"
                group = "build"

                from(licensesFileTree)
                into(frameworkLicensesDirectoryProvider)
            }

            linkTaskProvider.configure {
                finalizedBy(syncLicensesTaskProvider)
            }
        }
    }
}

private fun KotlinSourceSet.configureNativeKotlin() {
    kotlin.srcDirs("src/native/kotlin")
}
