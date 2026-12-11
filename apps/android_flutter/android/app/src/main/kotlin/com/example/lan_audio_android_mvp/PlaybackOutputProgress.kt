package com.example.lan_audio_android_mvp

// Sample only while submitting audio frames. A long gap between observations
// starts a new window because the app may have been suspended or buffering.
internal class PlaybackOutputProgress {
    private var lastSampleAtMs: Long? = null
    private var lastCallbackCount = 0L
    private var lastProgressAtMs = 0L

    fun isStalled(callbackCount: Long, nowMs: Long): Boolean {
        val previous = lastSampleAtMs
        if (previous == null || nowMs - previous > 2_000L || callbackCount != lastCallbackCount) {
            lastProgressAtMs = nowMs
        }
        lastSampleAtMs = nowMs
        lastCallbackCount = callbackCount
        return nowMs - lastProgressAtMs >= 3_000L
    }

    fun reset() {
        lastSampleAtMs = null
    }
}
