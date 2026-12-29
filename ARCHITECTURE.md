# Architecture

## Distribution

One APK contains both the user-facing Android app and the LSPosed module entry point. The package ID is `com.liquidsystem`.

## Module integration

The project uses the modern LSPosed/libxposed API 102:
- Entry: `META-INF/xposed/java_init.list`
- Metadata: `META-INF/xposed/module.prop`
- Static scope: `META-INF/xposed/scope.list`
- Entry class: `com.liquidsystem.hooks.LiquidSystemModule`

The initial scope is intentionally limited to `com.android.systemui`. The app process is not included in its own scope. System-server scope is not enabled until a verified feature requires it.

## Lifecycle

The module currently logs module load, SystemUI package load, and SystemUI package-ready callbacks. No target methods are hooked in 1.0.0.

## Configuration

The dashboard currently persists feature preferences in app-private SharedPreferences. Those values are not yet consumed by the injected SystemUI process. A later phase will replace this with a versioned, validated LSPosed remote-preferences/file bridge and explicit schema migrations.

## Graphics

The first build contains no persistent renderer or background graphics service. Feature-specific rendering will be hosted in the process that owns the corresponding system UI, with strict lifecycle cleanup and per-feature failure isolation.
