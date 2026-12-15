package com.handtracker.fingerspark

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class SparkBackgroundView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {
    private val grid = Paint().apply {
        color = 0x0CFFFFFF
        strokeWidth = resources.displayMetrics.density
    }

    override fun onDraw(canvas: Canvas) {
        val step = 32f * resources.displayMetrics.density
        var x = (width / 2f) % step
        while (x < width) {
            canvas.drawLine(x, 0f, x, height.toFloat(), grid)
            x += step
        }
        var y = 0f
        while (y < height) {
            canvas.drawLine(0f, y, width.toFloat(), y, grid)
            y += step
        }
    }

    init {
        setBackgroundColor(SparkStyle.surface)
        importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO
    }
}
