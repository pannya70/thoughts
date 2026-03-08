package com.helloworld.ui.components

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput

fun Modifier.doubleTapDetector(
    onDoubleTap: () -> Unit,
    tapTimeoutMs: Long = 600L
): Modifier {
    return this.pointerInput(Unit) {
        var tapCount = 0
        var lastTapTime = 0L
        
        detectTapGestures(
            onTap = {
                val currentTime = System.currentTimeMillis()
                
                if (currentTime - lastTapTime <= tapTimeoutMs) {
                    tapCount++
                    if (tapCount >= 2) {
                        onDoubleTap()
                        tapCount = 0
                        lastTapTime = 0L
                    }
                } else {
                    tapCount = 1
                }
                
                lastTapTime = currentTime
            }
        )
    }
}
