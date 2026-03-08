package com.helloworld.preferences

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

object AppPreferences {
    private const val PREFS_NAME = "app_preferences"
    private const val KEY_DARK_THEME = "dark_theme"
    private const val KEY_FONT_FAMILY = "font_family"
    
    private fun getEncryptedPrefs(context: Context): android.content.SharedPreferences {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
        
        return EncryptedSharedPreferences.create(
            context,
            PREFS_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }
    
    fun isDarkTheme(context: Context): Boolean {
        return getEncryptedPrefs(context).getBoolean(KEY_DARK_THEME, false)
    }
    
    fun setDarkTheme(context: Context, isDark: Boolean) {
        getEncryptedPrefs(context).edit().putBoolean(KEY_DARK_THEME, isDark).apply()
    }
    
    fun getFontFamily(context: Context): String {
        return getEncryptedPrefs(context).getString(KEY_FONT_FAMILY, "serif") ?: "serif"
    }
    
    fun setFontFamily(context: Context, fontFamily: String) {
        getEncryptedPrefs(context).edit().putString(KEY_FONT_FAMILY, fontFamily).apply()
    }
}
