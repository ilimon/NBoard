package com.codepotro.borno.feature.ime.ui.kaomoji

/** Bundled offline kaomoji (text emoticons), grouped by category. */
data class KaomojiCategory(val name: String, val entries: List<String>)

object KaomojiCatalog {

    val categories: List<KaomojiCategory> = listOf(
        KaomojiCategory("Happy", listOf(
            "(^_^)", "(^∇^)", "(⌒▽⌒)", "(≡^∇^≡)", "(￣∇￣)", "(≧∇≦)", "(∩_∩)", "(^_^)v",
            "(╯▽╰)", "(≧ω≦)", "(◕‿◕)", "(｡◕‿◕｡)", "(¬__¬)", "(˶‿˵)", "(≧◡≦)",
            "(●ˍ●)", "(´▽`)", "(≧▽≦)", "(⌣‿⌣)", "(˘ᵕ˘)", "(˶^ᵕ^˶)"
        )),
        KaomojiCategory("Love", listOf(
            "(<3)", "(≧♥≦)", "(♥‿♥)", "(♡‿♡)", "(≧ω≦)♡", "(˶ᵔᵕᵔ˶)♡", "(⌒‿⌒)♡",
            "(≧∇≦)♥", "(｡♥‿♥｡)", "(♥ω♥)", "(˘ε˘)♡", "(≧◡≦)♡"
        )),
        KaomojiCategory("Sad", listOf(
            "(T_T)", "(ಥ﹏ಥ)", "(︶︹︶)", "(︿︿)", "(≖_≖)", "(；﹏；)", "(｡•́︿•̀｡)",
            "(╯︿╰)", "(༎ຶ‿༎ຶ)", "(˃̶﹏˂̶)", "(≖͜≖)", "(︵‿︵)", "(ˌ٠ˌ)"
        )),
        KaomojiCategory("Fun", listOf(
            "(≡^ω^≡)", "(°ω°)", "(◕ω◕)", "(°◡°)", "(◔_◔)", "( ఠൠ)", "(ﾉ≧∀≦)ﾉ",
            "(●´ω｀●)", "(⌐■_■)", "(◣_◢)", "(͡°͜ʖ͡°)", "(◕‿◕)", "(≧ω≦)", "(ಠ_ಠ)"
        )),
        KaomojiCategory("Animals", listOf(
            "(=^_^=)", "(=^․^=)", "(=^·^=)", "(=^._.=)", "(^·^)", "(ᵔᴥᵔ)", "(•⌄•)",
            "(ꈍᴗꈍ)", "(•_•)", "(•̀ᴗ•̀)", "(=⋅ω⋅=)", "(⁾⁾(∩˃̤ω˂̤∩)⁾⁾)"
        ))
    )

    val all: List<String> = categories.flatMap { it.entries }
}
