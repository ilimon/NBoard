package com.codepotro.borno.feature.ime

/**
 * Tracks the last phonetic auto-correction commit so backspace can restore the
 * original typed spelling. Pure state — no Android dependencies.
 *
 * The correction is recorded only when a corrected word is committed (space),
 * and consumed only on backspace. Nothing is added to the per-keystroke path.
 */
class AutoCorrectionUndo {

    data class Entry(val raw: String, val corrected: String, val atMs: Long)

    private var entry: Entry? = null

    /** Records a correction commit. Identical raw/corrected pairs are ignored. */
    fun record(raw: String, corrected: String, atMs: Long) {
        if (raw.isNotEmpty() && corrected.isNotEmpty() && raw != corrected) {
            entry = Entry(raw, corrected, atMs)
        }
    }

    /** The corrected text awaiting a possible undo, for sizing the text lookup. */
    val pendingCorrected: String?
        get() = entry?.corrected

    /**
     * Consumes the pending correction. Returns the original raw spelling when
     [textBeforeCursor] still ends with the corrected word plus its trailing
     space and the entry is within [windowMs]; otherwise null. Always clears
     the entry, so a stale correction cannot be undone later.
     */
    fun consumeUndo(
        textBeforeCursor: String?,
        nowMs: Long,
        windowMs: Long = DEFAULT_WINDOW_MS
    ): String? {
        val e = entry ?: return null
        entry = null
        if (nowMs - e.atMs > windowMs) return null
        if (textBeforeCursor == null || !textBeforeCursor.endsWith(e.corrected + " ")) return null
        return e.raw
    }

    fun clear() {
        entry = null
    }

    companion object {
        const val DEFAULT_WINDOW_MS: Long = 5000L
    }
}
