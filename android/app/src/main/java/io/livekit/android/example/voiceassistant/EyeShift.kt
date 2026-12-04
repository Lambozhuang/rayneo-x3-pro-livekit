package io.livekit.android.example.voiceassistant

import android.content.Intent
import android.util.Log

/**
 * How far each eye's picture is moved toward the nose for this launch, in pixels: 0 unless the launch said otherwise
 * (`--ei eye_shift <n>`, `glasses.ps1 -EyeShift n`); a launch without it is back at 0, like Uplink.
 *
 * With the left eye's picture moved right and the right eye's moved left, the eyes turn inward to fuse the two, and
 * the screen is seen nearer than the glasses show it by themselves; a negative value turns the eyes outward and puts
 * it farther. RayNeo's SDK does the same in `make3DEffect` (its page "3D Effect Implementation"). The shift changes
 * where the eyes converge and not where they focus: the focus stays at the optics' virtual image, 2 to 5 m by RayNeo's
 * design specification, which asks for content at 1.7 to 5 m. At the display's 27 pixels a degree and 63 mm between
 * the eyes, a screen seen at 1 m takes 24 px an eye when the unshifted screen is seen at 2 m, 39 px when at 5 m and
 * 49 px when far away; where the unshifted screen is seen is in no document and has to be found on the glasses.
 *
 * The parameter is there because participants of the user study asked whether the screen could be nearer. Tried on
 * the mock screen on 2026-11-19, 70 to 80 px put the screen at the distance of the bricks on the desk for the user, a
 * little out of focus, and glancing from the bricks to the screen no longer took a turn of the eyes; the day after
 * the user found the mock screen right at 90 and shifts of 120 and 160 too much. [ui.Eyes] moves the pictures and
 * narrows each eye by twice the shift, and the call's layout gives the narrower eye smaller squares and its hint more
 * lines (ui.CallLayout).
 */
object EyeShift {
    const val EXTRA = "eye_shift"
    // At 160 each eye is left half its width and the call's squares are 41 px; the call's layout was looked at up to 90.
    private const val MAX_PX = 160

    var px = 0
        private set

    fun applyIntent(intent: Intent?) {
        px = intent?.getIntExtra(EXTRA, 0)?.coerceIn(-MAX_PX, MAX_PX) ?: 0
        if (px != 0) Log.i(TAG, "each eye's picture is moved $px px toward the nose for this launch")
    }

    private const val TAG = "rayneo-call"
}
