package com.cascade.dancestudio.ui.animated

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import java.util.ArrayList
import java.util.List
import java.util.Random

class AnimatedBackgroundView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private data class Particle(
        var x: Float,
        var y: Float,
        var vx: Float,
        var vy: Float,
        var size: Float
    )

    private val particles = ArrayList<Particle>()
    private val bgPaint = Paint()
    private val gridPaint = Paint()
    private val particlePaint = Paint()
    private val linePaint = Paint()
    private val random = Random()

    private var initialized = false
    private var particleCount = 100
    private var gridSize = 50f
    private var maxConnectionDistance = 150f

    init {
        // Фон (дельта‑заливка, как rgba(10, 14, 39, 0.1))
        bgPaint.color = Color.argb(26, 10, 14, 39) // 0.1 * 255 ≈ 26

        // Сетка
        gridPaint.color = Color.argb(26, 0, 217, 255) // rgba(0, 217, 255, 0.1)
        gridPaint.strokeWidth = 1f

        // Частицы
        particlePaint.color = Color.argb(153, 0, 217, 255) // rgba(0, 217, 255, 0.6)
        particlePaint.style = Paint.Style.FILL

        // Линии между частицами
        linePaint.color = Color.argb(51, 0, 217, 255) // базовый цвет, альфу будем менять
        linePaint.strokeWidth = 1f

        isFocusable = false
        isClickable = false
    }

    private fun ensureInitialized(width: Int, height: Int) {
        if (initialized || width <= 0 || height <= 0) return

        particles.clear()
        for (i in 0 until particleCount) {
            val p = Particle(
                x = random.nextFloat() * width,
                y = random.nextFloat() * height,
                vx = (random.nextFloat() - 0.5f) * 0.5f,
                vy = (random.nextFloat() - 0.5f) * 0.5f,
                size = random.nextFloat() * 2f + 1f
            )
            particles.add(p)
        }

        initialized = true
    }

    override fun onDraw(canvas: Canvas?) {
        super.onDraw(canvas) ?: return

        val w = width
        val h = height
        if (w <= 0 || h <= 0) return

        ensureInitialized(w, h)

        // Градиентный фон: проще всего через однотонный тёмный + лёгкая заливка,
        // а градиент задать через background XML/shape (см. ниже в layout).
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), bgPaint)

        // Сетка
        for (x in 0 until w step gridSize.toInt()) {
            canvas.drawLine(x.toFloat(), 0f, x.toFloat(), h.toFloat(), gridPaint)
        }
        for (y in 0 until h step gridSize.toInt()) {
            canvas.drawLine(0f, y.toFloat(), w.toFloat(), y.toFloat(), gridPaint)
        }

        // Обновление и рисование частиц
        for (i in particles.indices) {
            val p = particles[i]

            p.x += p.vx
            p.y += p.vy

            // Отскок от краёв
            if (p.x < 0 || p.x > w) p.vx *= -1f
            if (p.y < 0 || p.y > h) p.vy *= -1f

            // Точка
            canvas.drawCircle(p.x, p.y, p.size, particlePaint)

            // Линии до соседних
            for (j in i + 1 until particles.size) {
                val o = particles[j]
                val dx = p.x - o.x
                val dy = p.y - o.y
                val dist = kotlin.math.sqrt((dx * dx + dy * dy).toDouble()).toFloat()
                if (dist < maxConnectionDistance) {
                    val alphaFactor = 0.2f * (1f - dist / maxConnectionDistance) // как в TS
                    val alpha = (alphaFactor * 255).toInt()
                    linePaint.alpha = alpha
                    canvas.drawLine(p.x, p.y, o.x, o.y, linePaint)
                }
            }
        }

        // Следующий кадр
        postInvalidateOnAnimation()
    }
}