package com.asiradnan.periodictable

import android.content.Context
import androidx.core.content.edit
import com.asiradnan.periodictable.i18n.AppLanguage

object ThemePreference {
    private const val PREF_NAME = "AppPreferences"
    private const val KEY_DARK_MODE = "dark_mode"
    private const val KEY_LEGACY_LANGUAGE = "language"
    private const val KEY_LANGUAGE_CODE = "language_code"

    fun saveDarkMode(context: Context, isDarkMode: Boolean) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit { putBoolean(KEY_DARK_MODE, isDarkMode) }
    }

    fun getDarkMode(context: Context): Boolean? {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return if (sharedPreferences.contains(KEY_DARK_MODE)) {
            sharedPreferences.getBoolean(KEY_DARK_MODE, false)
        } else {
            null
        }
    }

    fun saveLanguage(context: Context, language: AppLanguage) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit { putString(KEY_LANGUAGE_CODE, language.code) }
    }

    fun getLanguage(context: Context): AppLanguage {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        if (sharedPreferences.contains(KEY_LANGUAGE_CODE)) {
            return AppLanguage.fromCode(sharedPreferences.getString(KEY_LANGUAGE_CODE, null))
        }
        if (sharedPreferences.contains(KEY_LEGACY_LANGUAGE)) {
            val wasEnglish = runCatching {
                sharedPreferences.getBoolean(KEY_LEGACY_LANGUAGE, true)
            }.getOrDefault(true)
            return if (wasEnglish) AppLanguage.ENGLISH else AppLanguage.BANGLA
        }
        return AppLanguage.ENGLISH
    }
}
