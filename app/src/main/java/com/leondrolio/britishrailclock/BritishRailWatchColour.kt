package com.leondrolio.britishrailclock

import android.content.Context
import android.graphics.Paint
import android.graphics.drawable.Drawable
import androidx.core.content.res.ResourcesCompat

data class BritishRailWatchColour(
    val backgroundColour: Int,
    val innerCircle: Drawable,
    val outerCircle: Drawable,
    val font: Paint,
) {
    companion object {
        fun getColours(
            context: Context,
            palette: BritishRailWatchColourPalette
        ): BritishRailWatchColour {
            val paint = Paint()
            paint.typeface = ResourcesCompat.getFont(context, palette.font)
            paint.textAlign = Paint.Align.CENTER
            paint.color = context.getColor(palette.textColour)
            paint.textSize = 100f
            paint.isAntiAlias = true

            return BritishRailWatchColour(
                backgroundColour = context.getColor(palette.backgroundColour),
                innerCircle = ResourcesCompat.getDrawable(context.resources, palette.innerCircle, null)!!,
                outerCircle = ResourcesCompat.getDrawable(context.resources, palette.outerCircle, null)!!,
                font = paint,
            )
        }
    }
}
