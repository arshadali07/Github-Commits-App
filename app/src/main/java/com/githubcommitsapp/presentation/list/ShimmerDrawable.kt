package com.githubcommitsapp.presentation.list

import android.animation.ValueAnimator
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.Rect
import android.graphics.Shader
import android.graphics.drawable.Drawable
import androidx.core.graphics.toColorInt

class ShimmerDrawable(
    private val baseColor: Int = "#E0E0E0".toColorInt(),
    private val shimmerColor: Int = "#FFFFFF".toColorInt(),
    private val duration: Long = 1500L
) : Drawable(), ValueAnimator.AnimatorUpdateListener {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var shimmerGradient: LinearGradient? = null
    private var animator: ValueAnimator? = null
    private var shimmerOffset = 0f
    private val gradientMatrix = Matrix()

    init {
        setupAnimation()
        startShimmer()
    }

    override fun draw(canvas: Canvas) {
        val bounds = bounds
        if (bounds.isEmpty) return

        // Draw base color
        paint.color = baseColor
        paint.shader = null
        canvas.drawRect(bounds, paint)

        // Draw shimmer effect
        if (shimmerGradient == null) {
            createShimmerGradient(bounds.width().toFloat())
        }

        paint.shader = shimmerGradient
        gradientMatrix.setTranslate(shimmerOffset, 0f)
        shimmerGradient?.setLocalMatrix(gradientMatrix)
        canvas.drawRect(bounds, paint)
    }

    private fun createShimmerGradient(width: Float) {
        val shimmerWidth = width * 0.3f
        shimmerGradient = LinearGradient(
            0f, 0f, shimmerWidth, shimmerWidth,  // Creates 45° diagonal
            intArrayOf(
                Color.TRANSPARENT,
                shimmerColor,
                Color.TRANSPARENT
            ),
            floatArrayOf(0f, 0.5f, 1f),
            Shader.TileMode.CLAMP
        )
    }

    private fun setupAnimation() {
        animator = ValueAnimator.ofFloat(-1f, 2f).apply {
            this.duration = this@ShimmerDrawable.duration
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.RESTART
            addUpdateListener(this@ShimmerDrawable)
        }
    }

    override fun onAnimationUpdate(animation: ValueAnimator) {
        val bounds = bounds
        if (bounds.isEmpty) return

        val animatedValue = animation.animatedValue as Float
        shimmerOffset = animatedValue * bounds.width()
        invalidateSelf()
    }

    private fun startShimmer() {
        animator?.start()
    }

    override fun setAlpha(alpha: Int) {
        paint.alpha = alpha
    }

    override fun setColorFilter(colorFilter: ColorFilter?) {
        paint.colorFilter = colorFilter
    }

    @Deprecated("Deprecated in Java",
        ReplaceWith("PixelFormat.TRANSLUCENT", "android.graphics.PixelFormat")
    )
    override fun getOpacity(): Int = PixelFormat.TRANSLUCENT

    override fun onBoundsChange(bounds: Rect) {
        super.onBoundsChange(bounds)
        shimmerGradient = null // Recreate gradient with new bounds
    }
}