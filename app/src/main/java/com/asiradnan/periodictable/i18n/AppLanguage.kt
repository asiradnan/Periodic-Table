package com.asiradnan.periodictable.i18n

enum class AppLanguage(
    val code: String,
    val nativeName: String,
    val englishName: String,
    val isRtl: Boolean = false,
    private val localizedDigits: String? = null,
) {
    ENGLISH("en", "English", "English"),
    BANGLA("bn", "বাংলা", "Bangla", localizedDigits = "০১২৩৪৫৬৭৮৯"),
    HINDI("hi", "हिन्दी", "Hindi", localizedDigits = "०१२३४५६७८९"),
    ARABIC("ar", "العربية", "Arabic", isRtl = true, localizedDigits = "٠١٢٣٤٥٦٧٨٩"),
    URDU("ur", "اردو", "Urdu", isRtl = true, localizedDigits = "۰۱۲۳۴۵۶۷۸۹"),
    SPANISH("es", "Español", "Spanish"),
    FRENCH("fr", "Français", "French"),
    GERMAN("de", "Deutsch", "German"),
    JAPANESE("ja", "日本語", "Japanese"),
    CHINESE("zh", "简体中文", "Chinese (Simplified)");

    fun formatDigits(input: String): String {
        val digits = localizedDigits ?: return input
        return buildString(input.length) {
            for (ch in input) {
                if (ch in '0'..'9') {
                    append(digits[ch - '0'])
                } else {
                    append(ch)
                }
            }
        }
    }

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}
