package com.codepotro.borno.feature.ime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AutoCorrectionUndoTest {

    private val undo = AutoCorrectionUndo()

    @Test
    fun `record and consume undo restores raw spelling`() {
        undo.record("leyout", "লেআউট", atMs = 1000L)
        assertEquals("লেআউট", undo.pendingCorrected)
        assertEquals("leyout", undo.consumeUndo("লেআউট ", nowMs = 2000L))
        assertNull(undo.pendingCorrected)
    }

    @Test
    fun `consume undo fails when text no longer matches`() {
        undo.record("leyout", "লেআউট", atMs = 1000L)
        assertNull(undo.consumeUndo("অন্য কথা ", nowMs = 2000L))
        assertNull(undo.pendingCorrected)
    }

    @Test
    fun `consume undo fails after window expires`() {
        undo.record("leyout", "লেআউট", atMs = 1000L)
        assertNull(undo.consumeUndo("লেআউট ", nowMs = 1000L + AutoCorrectionUndo.DEFAULT_WINDOW_MS + 1))
    }

    @Test
    fun `identical raw and corrected is not recorded`() {
        undo.record("ami", "ami", atMs = 1000L)
        assertNull(undo.pendingCorrected)
    }

    @Test
    fun `empty values are not recorded`() {
        undo.record("", "লেআউট", atMs = 1000L)
        undo.record("leyout", "", atMs = 1000L)
        assertNull(undo.pendingCorrected)
    }

    @Test
    fun `new record replaces previous entry`() {
        undo.record("leyout", "লেআউট", atMs = 1000L)
        undo.record("dorkar", "দরকার", atMs = 2000L)
        assertEquals("দরকার", undo.pendingCorrected)
        assertEquals("dorkar", undo.consumeUndo("দরকার ", nowMs = 2500L))
    }

    @Test
    fun `clear drops the entry`() {
        undo.record("leyout", "লেআউট", atMs = 1000L)
        undo.clear()
        assertNull(undo.consumeUndo("লেআউট ", nowMs = 2000L))
    }

    @Test
    fun `consume on empty state returns null`() {
        assertNull(undo.consumeUndo("লেআউট ", nowMs = 2000L))
    }
}
