package com.leondrolio.britishrailclock

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.FontRes

enum class BritishRailWatchColourPalette(
    val id: String,
    @ColorRes val backgroundColour: Int,
    @ColorRes val dialColour: Int,
    @ColorRes val textColour: Int,
    @DrawableRes val innerCircle: Int,
    @DrawableRes val outerCircle: Int,
    @FontRes val font: Int,
) {
    BRITISH_RAIL(
        id = "british rail",
        backgroundColour = R.color.rail_background_colour,
        dialColour = R.color.rail_dial_colour,
        textColour = R.color.rail_text_colour,
        innerCircle = R.drawable.clock_inner,
        outerCircle = R.drawable.clock_outer,
        font = R.font.ra_numerics,
    )
}