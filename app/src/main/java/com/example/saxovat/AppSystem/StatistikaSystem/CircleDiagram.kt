package com.example.saxovat.ui.app_systems.StatistikaFragment

import android.content.Context
import android.graphics.*
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat

class CircleDiagram @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var numbers: List<Int> = listOf(30, 40, 30) // Default values
    private var colors: List<Int> = listOf(Color.RED, Color.GREEN, Color.BLUE) // Default colors
    private var icons: List<Int> = listOf() // Iconlarni saqlash uchun
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val rectF = RectF()

    fun setData(numbers: List<Int>, colors: List<String>, icons: List<Int>) {
        this.numbers = numbers
        this.colors = colors.map { Color.parseColor(it) }
        this.icons = icons
        invalidate() // UI-ni qayta chizish
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (numbers.isEmpty()) return

        val total = numbers.sum().toFloat()
        var startAngle = -90f
        val size = width.coerceAtMost(height).toFloat() * 0.8f
        val left = (width - size) / 2
        val top = (height - size) / 2
        rectF.set(left, top, left + size, top + size)

        for (i in numbers.indices) {
            val sweepAngle = (numbers[i] / total) * 360
            paint.color = colors[i % colors.size]
            canvas.drawArc(rectF, startAngle, sweepAngle, true, paint)

            // Iconni joylashtirish
            if (i < icons.size) {
                val iconRes = icons[i]
                val drawable = ContextCompat.getDrawable(context, iconRes)
                drawable?.let {
                    val angle = Math.toRadians((startAngle + sweepAngle / 2).toDouble())
                    val centerX = (width / 2 + (size / 3 * Math.cos(angle))).toFloat()
                    val centerY = (height / 2 + (size / 3 * Math.sin(angle))).toFloat()
                    drawIcon(canvas, centerX, centerY, it)
                }
            }
            startAngle += sweepAngle
        }
    }

    private fun drawIcon(canvas: Canvas, cx: Float, cy: Float, drawable: Drawable) {
        val iconSize = 80  // Ikonning o‘lchami
        val left = (cx - iconSize / 2).toInt()
        val top = (cy - iconSize / 2).toInt()
        val right = (cx + iconSize / 2).toInt()
        val bottom = (cy + iconSize / 2).toInt()

        drawable.setBounds(left, top, right, bottom)
        drawable.draw(canvas)
    }
}
