package com.example.lan_audio_android_mvp

/**
 * Gives brief pauses room to drain, then keeps the output closed until real PCM
 * returns. Long runs of zero samples can cause Android vendors to pause a track.
 * Only exact digital silence counts, so quiet program audio is left alone.
 */
internal class PlaybackOutputIdle(private val idleAfterMs: Long = 2_000L) {
    private var lastAudibleAtMs: Long? = null

    fun shouldWrite(pcm: ByteArray?, nowMs: Long): Boolean {
        if (pcm != null && pcm.any { it != 0.toByte() }) {
            lastAudibleAtMs = nowMs
            return true
        }
        val lastAudible = lastAudibleAtMs ?: return false
        return nowMs - lastAudible < idleAfterMs
    }

    fun reset() {
        lastAudibleAtMs = null
    }
}
