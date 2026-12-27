package com.sandbox.autopainter

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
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
            textSize = 25f
            setTextColor(Color.rgb(180, 100, 255))
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Приложение установлено.\nАвтоматизация ещё разрабатывается."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 30)
        }

        layout.addView(title)
        layout.addView(status)
        setContentView(layout)
    }
}
