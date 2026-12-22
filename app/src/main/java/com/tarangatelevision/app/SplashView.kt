package com.tarangatelevision.app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Movie
import android.util.Log
import android.view.View

/** Plays the supplied animated GIF locally, with safe fallback if decoding fails. */
class SplashView(context: Context) : View(context) {
    private val movie: Movie? = try {
        context.assets.open("splash.gif").use { Movie.decodeStream(it) }
    } catch (error: Exception) {
        Log.e("TarongoTV", "Could not decode splash GIF", error)
        null
    }
    private val startedAt = android.os.SystemClock.uptimeMillis()

    init {
        setBackgroundColor(Color.rgb(9, 11, 26))
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val m = movie ?: return
        val movieWidth = m.width()
        val movieHeight = m.height()
        if (movieWidth <= 0 || movieHeight <= 0 || width <= 0 || height <= 0) return

        val duration = m.duration().takeIf { it > 0 } ?: 1850
        val elapsed = (android.os.SystemClock.uptimeMillis() - startedAt).toInt()
        m.setTime(elapsed % duration)

        val scale = minOf(width.toFloat() / movieWidth, height.toFloat() / movieHeight)
        val left = (width - movieWidth * scale) / 2f
        val top = (height - movieHeight * scale) / 2f
        canvas.save()
        canvas.translate(left, top)
        canvas.scale(scale, scale)
        m.draw(canvas, 0f, 0f)
        canvas.restore()

        if (elapsed < 1800) postInvalidateOnAnimation()
    }
}
