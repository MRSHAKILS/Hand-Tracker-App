package com.handtracker.fingerspark

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable

internal object SparkStyle {
    val ink = Color.parseColor("#19191D")
    val paper = Color.parseColor("#FFFCF4")
    val secondary = Color.parseColor("#CAC8D1")
    val surface = Color.parseColor("#17171B")
    val lime = Color.parseColor("#C3FA63")
    val pink = Color.parseColor("#FFA8CC")
    val rule = Color.parseColor("#46464E")

    fun surface(color: Int, radius: Float): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = radius
    }

    fun touchSurface(color: Int, radius: Float, lightRipple: Boolean = false): RippleDrawable = RippleDrawable(
        ColorStateList.valueOf(if (lightRipple) Color.argb(48, 255, 255, 255) else Color.argb(32, 28, 36, 38)),
        surface(color, radius),
        surface(Color.WHITE, radius)
    )
}
