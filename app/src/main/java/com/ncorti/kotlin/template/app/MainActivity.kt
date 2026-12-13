package com.ncorti.kotlin.template.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }
        root.addView(TextView(this).apply {
            textSize = 22f
            text = "Tiny Task"
        })
        root.addView(TextView(this).apply {
            textSize = 16f
            setPadding(0, 32, 0, 32)
            text = "1. Нажмите кнопку ниже и включите «Tiny Task» в специальных возможностях.\n\n" +
                "2. Появится плавающая панель поверх всех приложений.\n\n" +
                "● Rec — запись: действуйте как обычно, касания и свайпы сохраняются.\n" +
                "■ Stop — остановить запись или воспроизведение.\n" +
                "▶ Play — повторить запись.\n" +
                "Loop — зациклить повтор.\n\n" +
                "Панель можно перетаскивать за строку статуса."
        })
        root.addView(Button(this).apply {
            text = "Открыть настройки специальных возможностей"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        setContentView(root)
    }
}
