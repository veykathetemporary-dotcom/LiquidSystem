# Liquid System

Liquid System is a rooted Samsung Android customization framework with a unified app and an LSPosed module in the same APK.

## Project target

- Primary device: Samsung Galaxy S25
- Target environment: Android 17 / One UI 9
- Minimum Android version planned: Android 10 (API 29)
- Framework: LSPosed with modern libxposed API 102
- Initial release line: 1.0.x

## Current state — 1.0.0 foundation

This is the first foundation build, not the finished system modification.

Implemented in this phase:
- Single Android application package.
- Modern libxposed API 102 module entry point.
- Static module scope limited to `com.android.systemui`.
- Module lifecycle logging for SystemUI discovery.
- Initial dashboard and feature navigation.
- Local feature preference toggles.
- Non-destructive root availability probe (`su -c id`).

Not implemented yet:
- No notification interception or replacement.
- No app transition hooks.
- No volume panel hooks.
- No Samsung SystemUI modifications.
- No live blur or GPU fluid renderer.
- Dashboard preferences do not yet drive system hooks.
- LSPosed active status is intentionally reported as unverified.

## Build

The GitHub Actions workflow builds `app/build/outputs/apk/debug/app-debug.apk` on pushes and pull requests.

The first build uses Android SDK 37 and Java 17. The workflow installs the current platform-tools package explicitly; the retired standalone SDK `tools` package is not requested. The local assistant execution environment currently has Java 21 but no Android SDK or Gradle installation, so APK compilation must be verified by the GitHub Actions runner.

## Install and activate

1. Install `LiquidSystem-1.0.0.apk`.
2. Open LSPosed Manager.
3. Find Liquid System and enable it for System UI (`com.android.systemui`).
4. Perform a soft reboot.
5. Open Liquid System and check diagnostics.

Root is used only for a harmless `id` availability check in this foundation build. No system files are changed.

## Safety

Disabling the module in LSPosed and rebooting returns the target process to its unhooked Samsung implementation. This initial build registers no behavior-changing hooks.

## Documentation

See [ARCHITECTURE.md](ARCHITECTURE.md), [COMPATIBILITY.md](COMPATIBILITY.md), [FEATURE_STATUS.md](FEATURE_STATUS.md), [TROUBLESHOOTING.md](TROUBLESHOOTING.md), [CHANGELOG.md](CHANGELOG.md), and [LICENSES.md](LICENSES.md).
