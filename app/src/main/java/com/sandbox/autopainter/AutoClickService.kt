package com.sandbox.autopainter

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class AutoClickService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Получение событий экрана
    }

    override fun onInterrupt() {
        // Остановка службы
    }
}
