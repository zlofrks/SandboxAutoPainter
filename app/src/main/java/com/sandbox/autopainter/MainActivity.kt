package com.sandbox.autopainter

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(12, 12, 18))
        }

        val title = TextView(this).apply {
            text = "SANDBOX AUTO PAINTER"
            textSize = 24f
            setTextColor(Color.rgb(180, 100, 255))
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "Управление автоматизацией"
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 30)
        }

        val accessibilityButton = Button(this).apply {
            text = "ВКЛЮЧИТЬ СЛУЖБУ"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(accessibilityButton)

        setContentView(layout)
    }
}
