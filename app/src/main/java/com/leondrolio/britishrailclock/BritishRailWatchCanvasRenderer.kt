package com.leondrolio.britishrailclock

import android.content.Context
import android.graphics.Canvas
import android.graphics.Rect
import android.view.SurfaceHolder
import androidx.core.graphics.withRotation
import androidx.wear.watchface.ComplicationSlotsManager
import androidx.wear.watchface.Renderer
import androidx.wear.watchface.WatchState
import androidx.wear.watchface.style.CurrentUserStyleRepository
import java.time.ZonedDateTime

// Default for how long each frame is displayed at expected frame rate.
private const val FRAME_PERIOD_MS_DEFAULT: Long = 16L

class BritishRailWatchCanvasRenderer(
    private val context: Context,
    surfaceHolder: SurfaceHolder,
    watchState: WatchState,
    private val complicationSlotsManager: ComplicationSlotsManager,
    currentUserStyleRepository: CurrentUserStyleRepository,
    canvasType: Int
): Renderer.CanvasRenderer2<BritishRailWatchCanvasRenderer.BritishRailWatchSharedAssets>(
    surfaceHolder,
    currentUserStyleRepository,
    watchState,
    canvasType,
    FRAME_PERIOD_MS_DEFAULT,
    clearWithBackgroundTintBeforeRenderingHighlightLayer = false
) {
    var colours = BritishRailWatchColour.getColours(context, BritishRailWatchColourPalette.BRITISH_RAIL)

    override suspend fun createSharedAssets(): BritishRailWatchSharedAssets {
        return BritishRailWatchSharedAssets()
    }

    override fun render(
        canvas: Canvas,
        bounds: Rect,
        zonedDateTime: ZonedDateTime,
        sharedAssets: BritishRailWatchSharedAssets
    ) {
        canvas.drawColor(colours.backgroundColour)

        // TODO: I dont know how to setup the bounds properly
        colours.innerCircle.setBounds(0, 0, canvas.width, canvas.height)
        colours.outerCircle.setBounds(0, 0, canvas.width, canvas.height)

        val currentTime = zonedDateTime.toLocalTime()

        val nanosecondOfDay = currentTime.toNanoOfDay()
        val nanosecondsInAMinute = 60000000000;

        val hour = currentTime.hour.toString();
        val minute = currentTime.minute.toString().padStart(2, '0');

        val secondRotation = nanosecondOfDay.rem(nanosecondsInAMinute) * (360.0f / nanosecondsInAMinute) + 180

        canvas.withRotation(secondRotation, bounds.exactCenterX(), bounds.exactCenterY()) {
            colours.innerCircle.draw(canvas)
        }

        canvas.withRotation(-secondRotation, bounds.exactCenterX(), bounds.exactCenterY()) {
            colours.outerCircle.draw(canvas)
        }

        val ypos = bounds.exactCenterY() - ((colours.font.descent() + colours.font.ascent()) / 2)
        canvas.drawText("$hour:$minute", bounds.exactCenterX(), ypos, colours.font)
    }

    override fun renderHighlightLayer(
        canvas: Canvas,
        bounds: Rect,
        zonedDateTime: ZonedDateTime,
        sharedAssets: BritishRailWatchSharedAssets
    ) {
        canvas.drawColor(renderParameters.highlightLayer!!.backgroundTint)
    }

    class BritishRailWatchSharedAssets : SharedAssets {
        override fun onDestroy() {
        }
    }
}