package com.codepotro.borno.data.dictionary

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class BlockedSuggestionsRepositoryTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun testBlockAndQuery() {
        val repo = BlockedSuggestionsRepository(tempFolder.root)
        repo.block("spamword")
        assertTrue(repo.isBlocked("spamword"))
        assertFalse(repo.isBlocked("otherword"))
        assertEquals(listOf("spamword"), repo.blockedWords())
    }

    @Test
    fun testCaseInsensitive() {
        val repo = BlockedSuggestionsRepository(tempFolder.root)
        repo.block("SpamWord")
        assertTrue(repo.isBlocked("spamword"))
        assertTrue(repo.isBlocked("SPAMWORD"))
        assertEquals(listOf("spamword"), repo.blockedWords())
    }

    @Test
    fun testUnblockRemovesWord() {
        val repo = BlockedSuggestionsRepository(tempFolder.root)
        repo.block("spamword")
        repo.unblock("spamword")
        assertFalse(repo.isBlocked("spamword"))
        assertTrue(repo.blockedWords().isEmpty())
    }

    @Test
    fun testBlankWordIgnored() {
        val repo = BlockedSuggestionsRepository(tempFolder.root)
        repo.block("   ")
        assertTrue(repo.blockedWords().isEmpty())
    }

    @Test
    fun testPersistsAcrossInstances() {
        val first = BlockedSuggestionsRepository(tempFolder.root)
        first.block("spamword")

        val second = BlockedSuggestionsRepository(tempFolder.root)
        assertTrue(second.isBlocked("spamword"))
        assertEquals(listOf("spamword"), second.blockedWords())
    }

    @Test
    fun testUnblockPersistsAcrossInstances() {
        val first = BlockedSuggestionsRepository(tempFolder.root)
        first.block("spamword")
        first.unblock("spamword")

        val second = BlockedSuggestionsRepository(tempFolder.root)
        assertFalse(second.isBlocked("spamword"))
    }
}
