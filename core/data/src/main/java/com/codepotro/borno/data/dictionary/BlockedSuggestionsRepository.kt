package com.codepotro.borno.data.dictionary

import android.content.Context
import android.os.Build
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File
import java.util.concurrent.ConcurrentHashMap

@Serializable
private data class BlockedSuggestionsPayload(val words: List<String> = emptyList())

/**
 * Repository for suggestions the user blocked from the suggestion long-press menu.
 * File-backed and case-insensitive; lookups use an in-memory set and never touch disk.
 */
class BlockedSuggestionsRepository internal constructor(private val baseDir: File) {

    constructor(context: Context) : this(
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            val safe = if (context.isDeviceProtectedStorage) context else context.createDeviceProtectedStorageContext()
            safe.filesDir
        } else {
            context.filesDir
        }
    )

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = true
    }

    private val blocked = ConcurrentHashMap.newKeySet<String>()

    private val _wordsFlow = MutableStateFlow<List<String>>(emptyList())
    val wordsFlow: StateFlow<List<String>> = _wordsFlow.asStateFlow()

    private val storageFile: File by lazy { File(baseDir, "blocked_suggestions.json") }

    init {
        loadFromDisk()
    }

    fun isBlocked(word: String): Boolean = blocked.contains(normalize(word))

    fun block(word: String) {
        val clean = normalize(word)
        if (clean.isNotEmpty() && blocked.add(clean)) {
            publishAndSave()
        }
    }

    fun unblock(word: String) {
        val clean = normalize(word)
        if (blocked.remove(clean)) {
            publishAndSave()
        }
    }

    fun blockedWords(): List<String> = blocked.sorted()

    private fun normalize(word: String): String = word.trim().lowercase()

    private fun publishAndSave() {
        _wordsFlow.value = blockedWords()
        saveToDiskImmediate()
    }

    private fun saveToDiskImmediate() {
        try {
            val payload = BlockedSuggestionsPayload(words = blockedWords())
            val jsonString = json.encodeToString(BlockedSuggestionsPayload.serializer(), payload)
            val tempFile = File(baseDir, "blocked_suggestions.json.tmp")
            tempFile.writeText(jsonString)
            if (storageFile.exists()) {
                storageFile.delete()
            }
            tempFile.renameTo(storageFile)
        } catch (_: Throwable) {}
    }

    private fun loadFromDisk() {
        try {
            if (!storageFile.exists()) return
            val content = storageFile.readText()
            if (content.isBlank()) return
            val payload = json.decodeFromString(BlockedSuggestionsPayload.serializer(), content)
            payload.words.map { normalize(it) }.filter { it.isNotEmpty() }.forEach { blocked.add(it) }
            _wordsFlow.value = blockedWords()
        } catch (_: Throwable) {}
    }

    companion object {
        @Volatile
        private var instance: BlockedSuggestionsRepository? = null

        fun getInstance(context: Context): BlockedSuggestionsRepository {
            return instance ?: synchronized(this) {
                instance ?: BlockedSuggestionsRepository(context.applicationContext).also {
                    instance = it
                }
            }
        }
    }
}
