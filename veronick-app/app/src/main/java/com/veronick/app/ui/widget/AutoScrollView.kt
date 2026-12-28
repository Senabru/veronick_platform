package com.veronick.app.ui.widget

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.ViewGroup
import android.widget.HorizontalScrollView

class AutoScrollView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : HorizontalScrollView(context, attrs) {

    var pixelsPerFrame: Int = 3
    private val frameDelayMs: Long = 16 
    private val handler = Handler(Looper.getMainLooper())
    private var running = false

    private val step = object : Runnable {
        override fun run() { /* withheld */ }
    }

    fun startAutoScroll() { /* withheld */ }

    fun stopAutoScroll() { /* withheld */ }
}
