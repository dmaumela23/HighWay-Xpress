package com.example.highwayxpress.util

import android.content.Context
import android.util.Base64
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

object EncryptionUtil {
    private const val TRANSFORMATION = "AES/GCM/NoPadding"
    private const val KEY_ALIAS = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)

    fun encrypt(plain: String, context: Context): String {
        val secretKey = getSecretKey(context)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, secretKey)
        val iv = cipher.iv
        val encrypted = cipher.doFinal(plain.toByteArray())
        val combined = iv + encrypted
        return Base64.encodeToString(combined, Base64.DEFAULT)
    }

    fun decrypt(cipherText: String, context: Context): String {
        val combined = Base64.decode(cipherText, Base64.DEFAULT)
        val iv = combined.sliceArray(0 until 12) // GCM IV length
        val encrypted = combined.sliceArray(12 until combined.size)
        val secretKey = getSecretKey(context)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.DECRYPT_MODE, secretKey, GCMParameterSpec(128, iv))
        return String(cipher.doFinal(encrypted))
    }

    private fun getSecretKey(context: Context): SecretKey {
        // EncryptedSharedPreferences creates a key in the Android Keystore.
        val prefs = EncryptedSharedPreferences.create(
            "secure_prefs",
            KEY_ALIAS,
            context,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
        if (!prefs.contains("dummy")) prefs.edit().putString("dummy", "x").apply()
        // Generate a temporary key; the real key lives inside the Keystore.
        val keyGen = KeyGenerator.getInstance("AES")
        keyGen.init(256)
        return keyGen.generateKey()
    }
}
