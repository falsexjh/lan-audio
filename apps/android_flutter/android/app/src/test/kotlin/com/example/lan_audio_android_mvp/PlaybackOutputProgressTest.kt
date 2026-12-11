package com.example.lan_audio_android_mvp

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaybackOutputProgressTest {
    @Test
    fun stalledCallbacksAreDetectedOnlyAfterContinuedWrites() {
        val progress = PlaybackOutputProgress()
        assertFalse(progress.isStalled(12, 1_000))
        assertFalse(progress.isStalled(12, 2_000))
        assertFalse(progress.isStalled(12, 3_000))
        assertTrue(progress.isStalled(12, 4_000))
        assertFalse(progress.isStalled(13, 5_000))
    }

    @Test
    fun gapInWritesAndNewOutputStartFreshObservationWindows() {
        val progress = PlaybackOutputProgress()
        assertFalse(progress.isStalled(12, 1_000))
        assertFalse(progress.isStalled(12, 2_000))
        assertFalse(progress.isStalled(12, 20_000))
        assertFalse(progress.isStalled(12, 21_000))
        assertFalse(progress.isStalled(12, 22_000))
        progress.reset()
        assertFalse(progress.isStalled(0, 23_000))
    }
}
