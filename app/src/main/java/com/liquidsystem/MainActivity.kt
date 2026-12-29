package com.liquidsystem

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("liquid_system", MODE_PRIVATE) }
    private lateinit var rootStatus: TextView

    private val groups = linkedMapOf(
        "PRIORITY SYSTEM" to listOf("Notifications", "App animations", "Volume panel", "Control Center"),
        "LOCK SCREEN" to listOf("Fluid Clock", "Always On Display", "Fluid Print", "Fluid Lockbar", "Music Player", "Depth Effect"),
        "HOME SCREEN" to listOf("Fluid Icons", "Fluid Widgets", "Home Clock", "Page Swipes", "Unlock Fly-in"),
        "TOP OF SCREEN" to listOf("Fluid Island", "Fluid Bar", "Fluid Lyrics"),
        "SYSTEM EFFECTS" to listOf("Charging Animation", "Screenshot Animation", "Screen Recording", "Brightness", "Navigation Effects"),
        "TOOLS" to listOf("Diagnostics", "Settings", "Export configuration", "About")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(13, 18, 27)
        window.navigationBarColor = Color.rgb(13, 18, 27)
        window.decorView.systemUiVisibility = 0

        val scroll = ScrollView(this).apply {
            setBackgroundColor(Color.rgb(13, 18, 27))
            isFillViewport = true
        }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(36))
        }
        scroll.addView(content)
        setContentView(scroll)

        content.addView(label("LIQUID SYSTEM", 12, Color.rgb(147, 220, 218), true))
        content.addView(title("A calmer kind of system.", 29))
        content.addView(body("Liquid glass. Fluid motion. Your Samsung, reimagined.", 14))
        content.addView(space(22))

        val statusCard = card()
        statusCard.addView(label("FRAMEWORK STATUS", 10, 0xFF9FB5C5.toInt(), true))
        rootStatus = TextView(this).apply {
            text = "LSPosed: NOT VERIFIED"
            textSize = 17f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(8), 0, dp(4))
        }
        statusCard.addView(rootStatus)
        statusCard.addView(body("This build includes the module entry point. Activation must be confirmed in LSPosed Manager; opening this app does not mean the module is active.", 12))
        content.addView(statusCard)
        content.addView(space(14))

        val version = card()
        version.orientation = LinearLayout.HORIZONTAL
        version.gravity = Gravity.CENTER_VERTICAL
        version.addView(label("VERSION  1.0.0", 12, Color.WHITE, true), LinearLayout.LayoutParams(0, -2, 1f))
        version.addView(label("CHRISTMAS GLASS", 10, 0xFFFFD89B.toInt(), true))
        content.addView(version)
        content.addView(space(22))

        groups.forEach { (heading, features) ->
            content.addView(label(heading, 11, 0xFF9FB5C5.toInt(), true))
            content.addView(space(8))
            features.forEach { feature ->
                val item = card().apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                    isClickable = true
                    isFocusable = true
                    setOnClickListener { openFeature(feature) }
                }
                val name = TextView(this@MainActivity).apply {
                    text = feature
                    textSize = 15f
                    setTextColor(Color.WHITE)
                    typeface = Typeface.DEFAULT_BOLD
                }
                val state = TextView(this@MainActivity).apply {
                    text = if (prefs.getBoolean(key(feature), false)) "ON" else "SET UP"
                    textSize = 10f
                    setTextColor(0xFF9EDBD4.toInt())
                    typeface = Typeface.DEFAULT_BOLD
                }
                item.addView(name, LinearLayout.LayoutParams(0, -2, 1f))
                item.addView(state)
                content.addView(item)
                content.addView(space(8))
            }
            content.addView(space(14))
        }
        refreshRootStatus()
    }

    private fun openFeature(feature: String) {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(30), dp(24), dp(24))
            setBackgroundColor(Color.rgb(13, 18, 27))
        }
        page.addView(label("LIQUID SYSTEM  /  CONFIGURATION", 10, 0xFF9EDBD4.toInt(), true))
        page.addView(space(18))
        page.addView(title(feature, 27))
        page.addView(space(10))
        page.addView(body("Feature configuration is being built in phases. This control stores your preference; it does not claim that a system hook is already implemented.", 14))
        page.addView(space(20))
        if (feature !in listOf("Diagnostics", "Settings", "Export configuration", "About")) {
            val enabled = !prefs.getBoolean(key(feature), false)
            val toggle = TextView(this).apply {
                text = if (enabled) "ENABLE FEATURE" else "DISABLE FEATURE"
                gravity = Gravity.CENTER
                textSize = 13f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(Color.WHITE)
                background = rounded(0xFF245B5B.toInt(), 18)
                setPadding(dp(18), dp(16), dp(18), dp(16))
                setOnClickListener {
                    prefs.edit().putBoolean(key(feature), enabled).apply()
                    text = if (enabled) "ENABLED IN SETTINGS" else "DISABLED IN SETTINGS"
                }
            }
            page.addView(toggle)
        } else {
            page.addView(body(when (feature) {
                "Diagnostics" -> "Root access: checking\nLSPosed module: not verified\nSystemUI hooks: discovery only\nSamsung target: Galaxy S25 / Android 17 / One UI 9"
                "Settings" -> "Theme: Christmas Liquid Glass\nConfiguration: local preferences\nPerformance profiles and import/export are scheduled for the foundation phase."
                "Export configuration" -> "Configuration export is not implemented in this foundation build."
                else -> "Liquid System 1.0.0\nModern libxposed API 102 module scaffold.\nNo feature hooks are claimed as complete."
            }, 13))
        }
        page.addView(space(20))
        val back = TextView(this).apply {
            text = "BACK TO DASHBOARD"
            setTextColor(0xFF9EDBD4.toInt())
            textSize = 12f
            typeface = Typeface.DEFAULT_BOLD
            setOnClickListener { recreate() }
        }
        page.addView(back)
        setContentView(page)
    }

    private fun refreshRootStatus() {
        rootStatus.text = "LSPosed: NOT VERIFIED  •  ROOT: CHECKING"
        Thread {
            val granted = try {
                val process = Runtime.getRuntime().exec(arrayOf("su", "-c", "id"))
                val finished = process.waitFor()
                finished == 0
            } catch (_: Exception) { false }
            runOnUiThread {
                rootStatus.text = "LSPosed: NOT VERIFIED  •  ROOT: " + if (granted) "AVAILABLE" else "NOT GRANTED"
            }
        }.start()
    }

    private fun key(value: String) = "feature_" + value.lowercase().replace(" ", "_")

    private fun card() = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(15), dp(16), dp(15))
        background = rounded(0xFF202C39.toInt(), 20)
        elevation = dp(1).toFloat()
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(2) }
    }

    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
        setStroke(dp(1), 0x334D747A)
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean) = TextView(this).apply {
        this.text = text
        textSize = size.toFloat()
        setTextColor(color)
        if (bold) typeface = Typeface.DEFAULT_BOLD
        letterSpacing = 0.08f
    }

    private fun title(text: String, size: Int) = TextView(this).apply {
        this.text = text
        textSize = size.toFloat()
        setTextColor(Color.WHITE)
        typeface = Typeface.create("sans-serif", Typeface.NORMAL)
        setPadding(0, dp(8), 0, dp(6))
    }

    private fun body(text: String, size: Int) = TextView(this).apply {
        this.text = text
        textSize = size.toFloat()
        setTextColor(0xFFB5C4D0.toInt())
        setLineSpacing(dp(3).toFloat(), 1f)
    }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(height))
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
}
