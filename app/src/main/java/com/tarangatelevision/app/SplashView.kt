package com.tarangatelevision.app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Movie
import android.view.View
import java.io.IOException

/** Plays the supplied animated GIF locally, with no network dependency. */
class SplashView(context: Context) : View(context) {
    private val movie: Movie? = try {
        context.assets.open("splash.gif").use { Movie.decodeStream(it) }
    } catch (_: IOException) { null }
    private val startedAt = android.os.SystemClock.uptimeMillis()

    init { setBackgroundColor(Color.rgb(9, 11, 26)) }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val m = movie ?: return
        val duration = if (m.duration() > 0) m.duration() else 1850
        val elapsed = (android.os.SystemClock.uptimeMillis() - startedAt).toInt()
        m.setTime(elapsed % duration)
        val scale = minOf(width.toFloat() / m.width(), height.toFloat() / m.height())
        val left = (width - m.width() * scale) / 2f
        val top = (height - m.height() * scale) / 2f
        canvas.save()
        canvas.translate(left, top)
        canvas.scale(scale, scale)
        m.draw(canvas, 0f, 0f)
        canvas.restore()
        if (elapsed < 1800) postInvalidateOnAnimation()
    }
}
