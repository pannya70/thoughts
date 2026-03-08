package com.helloworld.security

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import java.security.SecureRandom

object KeyManager {
    private const val PREFS_NAME = "secure_prefs"
    private const val KEY_DB_PASSPHRASE = "db_passphrase"
    
    fun getOrCreateEncryptionKey(context: Context): ByteArray {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
        
        val sharedPreferences = EncryptedSharedPreferences.create(
            context,
            PREFS_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
        
        val existingKey = sharedPreferences.getString(KEY_DB_PASSPHRASE, null)
        
        return if (existingKey != null) {
            android.util.Base64.decode(existingKey, android.util.Base64.DEFAULT)
        } else {
            val newKey = ByteArray(32)
            SecureRandom().nextBytes(newKey)
            
            val encodedKey = android.util.Base64.encodeToString(newKey, android.util.Base64.DEFAULT)
            sharedPreferences.edit().putString(KEY_DB_PASSPHRASE, encodedKey).apply()
            
            newKey
        }
    }
}
