package com.codepotro.borno.feature.ime

import android.service.textservice.SpellCheckerService
import android.view.inputmethod.InputMethodManager
import android.view.textservice.SuggestionsInfo
import android.view.textservice.TextInfo

/**
 * Android spell checker service backed by the borno-engine dictionaries.
 * Suggestions come from the same on-device engine the keyboard uses.
 */
class NBoardSpellCheckerService : SpellCheckerService() {

    override fun createSession(): Session = EngineSession()

    private inner class EngineSession : Session() {
        override fun onCreate() {}

        override fun onGetSuggestions(textInfo: TextInfo, suggestionsLimit: Int): SuggestionsInfo {
            val word = textInfo.text?.trim().orEmpty()
            if (word.isEmpty()) return SuggestionsInfo(0, emptyArray())

            val baseLang = resolveBaseLang()
            NativeEngine.ensureInitialized(this@NBoardSpellCheckerService, baseLang)

            val inDictionary = NativeEngine.isDictionaryWord(word, baseLang)
            val suggestions = if (inDictionary) {
                emptyList()
            } else {
                NativeEngine.querySuggestions(word, baseLang, suggestionsLimit.coerceAtLeast(1))
            }

            val attributes = when {
                inDictionary -> SuggestionsInfo.RESULT_ATTR_IN_THE_DICTIONARY
                suggestions.isNotEmpty() -> SuggestionsInfo.RESULT_ATTR_LOOKS_LIKE_TYPO or
                        SuggestionsInfo.RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS
                else -> SuggestionsInfo.RESULT_ATTR_LOOKS_LIKE_TYPO
            }
            return SuggestionsInfo(attributes, suggestions.toTypedArray())
        }

        private fun resolveBaseLang(): String {
            val language = getSystemService(InputMethodManager::class.java)
                ?.currentInputMethodSubtype?.locale
            return when {
                language == null -> "bn"
                language.startsWith("bn") -> "bn"
                else -> "en"
            }
        }
    }
}
