import json
import os
import sys


inputs = json.loads(os.environ["INPUTS"] or "{}")
build_all = os.environ["GITHUB_EVENT_NAME"] == "push"


def select(group, targets):
    selected = [target for key, target in targets.items() if build_all or inputs.get("build-" + key)]
    if selected:
        with open(os.environ["GITHUB_OUTPUT"], "a") as output:
            print(f"{group}={json.dumps(selected)}", file=output)


def jvm(name, arch, runner, **options):
    return {"name": "JVM " + name, "arch": arch, "runner": runner, **options}


def apple(name, directory, sdk, arch, deployment, task="", runner="self-hosted"):
    return {
        "name": name,
        "directory": directory,
        "sdk": sdk,
        "arch": arch,
        "deployment": deployment,
        "task": task,
        "runner": runner,
    }


if not build_all and not inputs.get("run-generator") and not any(
    enabled for key, enabled in inputs.items() if key.startswith("build-")
):
    sys.exit("::error::Select 'Run API generator' or at least one build target")

ios = os.environ["TDL_IOS_DEPLOYMENT_TARGET"]
macos = os.environ["TDL_MACOS_DEPLOYMENT_TARGET"]
tvos = os.environ["TDL_TVOS_DEPLOYMENT_TARGET"]
watchos = os.environ["TDL_WATCHOS_DEPLOYMENT_TARGET"]
watchos_arm64 = os.environ["TDL_WATCHOS_DEPLOYMENT_TARGET_ARM64"]

select("jvm-linux", {
    "jvm-linux-arm64": jvm("Linux ARM64", "arm64", "ubuntu-22.04-arm", openssl="linux-aarch64"),
    "jvm-linux-x64": jvm("Linux x64", "x64", "ubuntu-22.04", openssl="linux-x86_64"),
})

select("jvm-macos", {
    "jvm-macos-arm64": jvm("macOS ARM64", "arm64", "self-hosted", directory="jvm/macos/arm64", deployment=macos),
    "jvm-macos-x64": jvm("macOS x64", "x86_64", "macos-26-intel", directory="jvm/macos/x64", deployment=macos),
})

select("jvm-windows", {
    "jvm-windows-arm64": jvm("Windows ARM64", "arm64", "windows-11-arm"),
    "jvm-windows-x64": jvm("Windows x64", "x64", "windows-2025"),
})

select("apple", {
    "ios-arm64": apple("iOS ARM64", "ios/arm64", "iphoneos", "arm64", ios),
    "ios-arm64-simulator": apple(
        "iOS ARM64 Simulator", "ios/arm64Simulator", "iphonesimulator", "arm64", ios, "ios:iosSimulatorArm64Test"
    ),
    "ios-x64-simulator": apple("iOS x64 Simulator", "ios/x64Simulator", "iphonesimulator", "x86_64", ios),
    "macos-arm64": apple("macOS ARM64", "macos/arm64", "macosx", "arm64", macos, "macos:runReleaseExecutableMacosArm64"),
    "macos-x64": apple(
        "macOS x64", "macos/x64", "macosx", "x86_64", macos, "macos:runReleaseExecutableMacosX64", "macos-26-intel"
    ),
    "tvos-arm64": apple("tvOS ARM64", "tvos/arm64", "appletvos", "arm64", tvos),
    "tvos-arm64-simulator": apple(
        "tvOS ARM64 Simulator", "tvos/arm64Simulator", "appletvsimulator", "arm64", tvos, "tvos:tvosSimulatorArm64Test"
    ),
    "tvos-x64-simulator": apple("tvOS x64 Simulator", "tvos/x64Simulator", "appletvsimulator", "x86_64", tvos),
    "watchos-arm64": apple("watchOS ARM64", "watchos/arm64", "watchos", "arm64", watchos_arm64),
    "watchos-arm64-32": apple("watchOS ARM64_32", "watchos/arm64_32", "watchos", "arm64_32", watchos),
    "watchos-arm64-simulator": apple(
        "watchOS ARM64 Simulator", "watchos/arm64Simulator", "watchsimulator", "arm64", watchos,
        "watchos:watchosSimulatorArm64Test"
    ),
    "watchos-x64-simulator": apple("watchOS x64 Simulator", "watchos/x64Simulator", "watchsimulator", "x86_64", watchos),
})

select("linux", {
    "linux-arm64": {
        "name": "Linux ARM64",
        "arch": "arm64",
        "target": "linuxArm64",
        "task": "linkReleaseExecutableLinuxArm64",
        "triple": "aarch64-unknown-linux-gnu",
        "openssl": "linux-aarch64",
        "cmake-args": "-DCMAKE_SYSTEM_NAME=Linux -DCMAKE_SYSTEM_PROCESSOR=aarch64",
        "cross-compile": True,
    },
    "linux-x64": {
        "name": "Linux x64",
        "arch": "x64",
        "target": "linuxX64",
        "task": "linkReleaseExecutableLinuxX64",
        "triple": "x86_64-unknown-linux-gnu",
        "openssl": "linux-x86_64",
        "cmake-args": "-DCMAKE_SYSTEM_NAME=Linux -DCMAKE_SYSTEM_PROCESSOR=x86_64",
        "cross-compile": False,
    },
})
