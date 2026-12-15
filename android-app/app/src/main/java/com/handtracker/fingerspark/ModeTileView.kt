package com.handtracker.fingerspark

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import kotlin.math.min

internal class ModeTileView @JvmOverloads constructor(context: Context, private val isPaint: Boolean = true) : LinearLayout(context) {
    private val artwork = ModeArtworkView(context, isPaint)
    private val copyStack = LinearLayout(context).apply { orientation = VERTICAL }
    private val titleView = TextView(context).apply {
        textSize = 24f
        typeface = Typeface.create("sans-serif-black", Typeface.NORMAL)
        setTextColor(SparkStyle.ink)
    }
    private val subtitleView = TextView(context).apply {
        textSize = 14f
        setTextColor(SparkStyle.ink)
    }
    private var compact: Boolean? = null

    init {
        isClickable = true
        isFocusable = true
        importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_YES
        background = SparkStyle.touchSurface(if (isPaint) SparkStyle.lime else SparkStyle.pink, dp(8).toFloat())
        setPadding(dp(14), dp(14), dp(14), dp(18))
        gravity = Gravity.CENTER_VERTICAL
        copyStack.importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
        val titleRow = LinearLayout(context).apply { gravity = Gravity.CENTER_VERTICAL }
        titleRow.addView(titleView, LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f))
        titleRow.addView(ImageView(context).apply {
            setImageResource(R.drawable.ic_arrow_forward)
            setColorFilter(SparkStyle.ink)
            rotation = -45f
        }, LayoutParams(dp(20), dp(20)).apply { marginStart = dp(4) })
        copyStack.addView(titleRow)
        copyStack.addView(subtitleView, LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT).apply {
            topMargin = dp(4)
        })
        addView(artwork)
        addView(copyStack)
        setCompact(false)
    }

    fun bindText(title: String, subtitle: String) {
        titleView.text = title
        subtitleView.text = subtitle
        contentDescription = "$title. $subtitle"
    }

    fun setCompact(value: Boolean) {
        if (compact == value) return
        compact = value
        orientation = if (value) HORIZONTAL else VERTICAL
        minimumHeight = dp(if (value) 112 else 196)
        artwork.layoutParams = LayoutParams(if (value) dp(62) else LayoutParams.MATCH_PARENT, dp(if (value) 72 else 84)).apply {
            marginEnd = if (value) dp(10) else 0
            bottomMargin = if (value) 0 else dp(12)
        }
        copyStack.layoutParams = if (value) LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f)
            else LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT)
    }

    override fun onInitializeAccessibilityNodeInfo(info: AccessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(info)
        info.className = "android.widget.Button"
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
}

private class ModeArtworkView @JvmOverloads constructor(context: Context, private val isPaint: Boolean = true) : View(context) {
    private val brush = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val shape = Path()

    init { importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val scale = min(width / 148f, height / 88f)
        canvas.save()
        canvas.translate((width - 148f * scale) / 2f, (height - 88f * scale) / 2f)
        canvas.scale(scale, scale)
        brush.color = SparkStyle.ink
        brush.style = Paint.Style.STROKE
        if (isPaint) {
            // A looping line ending at the tip of a striped marker.
            brush.strokeWidth = 7f
            shape.reset()
            shape.moveTo(10f, 61f)
            shape.cubicTo(16f, 30f, 54f, 24f, 45f, 51f)
            shape.cubicTo(37f, 76f, 13f, 64f, 29f, 53f)
            shape.cubicTo(45f, 42f, 47f, 77f, 68f, 66f)
            canvas.drawPath(shape, brush)
            canvas.translate(68f, 66f)
            canvas.rotate(-40f)
            shape.reset()
            shape.moveTo(0f, 0f)
            shape.lineTo(17f, -13f)
            shape.lineTo(74f, -13f)
            shape.lineTo(74f, 13f)
            shape.lineTo(17f, 13f)
            shape.close()
            brush.style = Paint.Style.FILL
            brush.color = SparkStyle.paper
            canvas.drawPath(shape, brush)
            brush.style = Paint.Style.STROKE
            brush.strokeWidth = 4f
            brush.color = SparkStyle.ink
            canvas.drawPath(shape, brush)
            canvas.drawLine(17f, -12f, 17f, 12f, brush)
            brush.style = Paint.Style.FILL
            canvas.drawRect(51f, -13f, 62f, 13f, brush)
            brush.color = SparkStyle.pink
            canvas.drawRect(64f, -11f, 72f, 11f, brush)
        } else {
            brush.style = Paint.Style.FILL
            for (i in 0..4) {
                brush.color = if (i % 2 == 0) SparkStyle.ink else SparkStyle.paper
                canvas.drawCircle(68f, 47f, 39f - i * 8f, brush)
            }
            shape.reset()
            shape.moveTo(99f, 22f)
            shape.lineTo(101f, 9f)
            shape.lineTo(115f, 1f)
            shape.lineTo(114f, 12f)
            shape.lineTo(127f, 15f)
            shape.lineTo(111f, 26f)
            shape.close()
            brush.color = SparkStyle.lime
            canvas.drawPath(shape, brush)
            brush.style = Paint.Style.STROKE
            brush.strokeWidth = 3f
            brush.color = SparkStyle.ink
            canvas.drawPath(shape, brush)
            brush.strokeWidth = 7f
            canvas.drawLine(68f, 47f, 112f, 13f, brush)
        }
        canvas.restore()
    }
}
