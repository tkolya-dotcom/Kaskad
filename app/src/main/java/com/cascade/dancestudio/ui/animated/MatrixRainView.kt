package com.cascade.dancestudio.ui.animated

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import java.util.Random

class MatrixRainView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val paint = Paint().apply {
        color = Color.GREEN
        textSize = 16f
        isAntiAlias = true
    }

    private val random = Random()
    private val drops = ArrayList<Int>()
    private val characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray()

    private var fontSize = 16
    private var columns = 0
    private var initialized = false

    override fun onDraw(canvas: Canvas?) {
        super.onDraw(canvas) ?: return

        val height = height
        val width = width
        if (height <= 0 || width <= 0) return

        if (!initialized) {
            initializeDrops(width)
            initialized = true
        }

        // Полупрозрачный черный фон для эффекта затухания
        canvas.drawColor(Color.argb(30, 0, 0, 0))

        // Рисуем капли
        for (i in drops.indices) {
            val text = characters[random.nextInt(characters.size)]
            val x = i * fontSize
            val y = drops[i] * fontSize
            canvas.drawText(text.toString(), x.toFloat(), y.toFloat(), paint)

            // Случайный сброс капли для создания эффекта
            if (drops[i] * fontSize > height && random.nextInt(50) > 48) {
                drops[i] = 0
            }
            drops[i]++
        }

        // Перерисовываем следующий кадр
        postInvalidateOnAnimation()
    }

    private fun initializeDrops(width: Int) {
        columns = width / fontSize
        for (i in 0 until columns) {
            drops.add(random.nextInt(50))
        }
    }
}