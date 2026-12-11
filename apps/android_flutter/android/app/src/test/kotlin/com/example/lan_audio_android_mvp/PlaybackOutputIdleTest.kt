package com.example.lan_audio_android_mvp

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaybackOutputIdleTest {
    private val silence = byteArrayOf(0, 0, 0, 0)
    private val quietPcm = byteArrayOf(1, 0, 0, 0)

    @Test
    fun longSilenceClosesOutputUntilFirstNonZeroBatch() {
        val idle = PlaybackOutputIdle()
        assertFalse(idle.shouldWrite(silence, 0))
        assertTrue(idle.shouldWrite(quietPcm, 100))
        assertTrue(idle.shouldWrite(silence, 2_099))
        assertFalse(idle.shouldWrite(silence, 2_100))
        assertFalse(idle.shouldWrite(silence, 65_000))
        assertTrue(idle.shouldWrite(quietPcm, 65_020))
    }

    @Test
    fun outputAlsoIdlesWhenPacketsStopAndResetDoesNotReusePreviousSession() {
        val idle = PlaybackOutputIdle()
        assertTrue(idle.shouldWrite(quietPcm, 100))
        assertTrue(idle.shouldWrite(null, 1_000))
        assertFalse(idle.shouldWrite(null, 3_000))
        assertTrue(idle.shouldWrite(quietPcm, 4_000))
        idle.reset()
        assertFalse(idle.shouldWrite(silence, 4_020))
    }
}
