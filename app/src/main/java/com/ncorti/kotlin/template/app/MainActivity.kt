package com.ncorti.kotlin.template.app

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Color
import android.graphics.Path
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.widget.Button
import android.widget.LinearLayout
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class TinyTaskService : AccessibilityService() {
    private var windowManager: WindowManager? = null
    private var panelView: LinearLayout? = null

    override fun onServiceConnected() {
        super.onServiceConnected()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        panelView = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setBackgroundColor(Color.parseColor("#CC222222"))
            setPadding(16, 16, 16, 16)

            addView(Button(context).apply {
                text = "▶ Play"
                setOnClickListener { performTestClick() }
            })
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 100
            y = 200
        }

        windowManager?.addView(panelView, params)
    }

    private fun performTestClick() {
        val path = Path().apply { moveTo(500f, 1000f) }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 100))
            .build()
        dispatchGesture(gesture, null, null)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}

    override fun onDestroy() {
        super.onDestroy()
        panelView?.let { windowManager?.removeView(it) }
    }
}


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
