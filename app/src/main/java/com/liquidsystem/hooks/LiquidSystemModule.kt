package com.liquidsystem.hooks

import android.util.Log
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.ModuleLoadedParam
import io.github.libxposed.api.XposedModuleInterface.PackageLoadedParam
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam

/**
 * Modern libxposed entry point.
 *
 * Phase 1 deliberately performs discovery and lifecycle logging only. Feature hooks are
 * registered only after their Samsung targets have been verified for the target build.
 */
class LiquidSystemModule : XposedModule() {
    override fun onModuleLoaded(param: ModuleLoadedParam) {
        log(
            Log.INFO,
            TAG,
            "Liquid System module loaded in process=${param.processName}; " +
                "framework=$frameworkName version=$frameworkVersionCode api=$apiVersion"
        )
    }

    override fun onPackageLoaded(param: PackageLoadedParam) {
        if (param.packageName == SYSTEM_UI_PACKAGE) {
            log(Log.INFO, TAG, "SystemUI package loaded; classLoader=${param.defaultClassLoader}")
        }
    }

    override fun onPackageReady(param: PackageReadyParam) {
        if (param.packageName == SYSTEM_UI_PACKAGE) {
            log(Log.INFO, TAG, "SystemUI package ready; module discovery phase active")
        }
    }

    private companion object {
        const val TAG = "LiquidSystem"
        const val SYSTEM_UI_PACKAGE = "com.android.systemui"
    }
}
