package com.example.highwayxpress.repository

import android.content.Context
import com.example.highwayxpress.data.local.SyncDao
import com.example.highwayxpress.data.local.SyncAction
import com.example.highwayxpress.data.local.UserDao
import com.example.highwayxpress.data.local.UserEntity
import com.example.highwayxpress.data.remote.ApiService
import com.example.highwayxpress.util.EncryptionUtil
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val userDao: UserDao,
    private val syncDao: SyncDao,
    private val api: ApiService,
    private val ctx: Context
) {
    private val firebaseAuth: FirebaseAuth = Firebase.auth

    suspend fun register(email: String, password: String, role: String, name: String?): Result<String> {
        return try {
            val cred = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            val uid = cred.user?.uid ?: return Result.failure(Exception("No UID"))
            val encrypted = EncryptionUtil.encrypt(password, ctx)
            userDao.insert(UserEntity(uid, email, role, name, encrypted, null))

            // Queue a user‑creation call for the remote API (offline‑first)
            syncDao.enqueue(
                SyncAction(
                    endpoint = "/users",
                    method = "POST",
                    payload = """{"uid":"$uid","email":"$email","role":"$role","displayName":"$name"}"""
                )
            )
            Result.success(uid)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun login(email: String, password: String): Result<UserEntity> {
        return try {
            firebaseAuth.signInWithEmailAndPassword(email, password).await()
            val uid = firebaseAuth.currentUser?.uid ?: return Result.failure(Exception("No UID"))
            val user = userDao.getUser(uid) ?: return Result.failure(Exception("User not found locally"))
            // Decrypt just to prove we can (Firebase already verified password)
            EncryptionUtil.decrypt(user.encryptedPwd!!, ctx)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signInWithGoogle(idToken: String): Result<UserEntity> {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        firebaseAuth.signInWithCredential(credential).await()
        val uid = firebaseAuth.currentUser?.uid ?: return Result.failure(Exception("No UID"))
        var user = userDao.getUser(uid)
        if (user == null) {
            user = UserEntity(
                uid = uid,
                email = firebaseAuth.currentUser?.email ?: "",
                role = "customer",
                displayName = firebaseAuth.currentUser?.displayName,
                encryptedPwd = null,
                fcmToken = null
            )
            userDao.insert(user)

            // Queue creation on the backend
            syncDao.enqueue(
                SyncAction(
                    endpoint = "/users",
                    method = "POST",
                    payload = """{"uid":"$uid","email":"${user.email}","role":"${user.role}","displayName":"${user.displayName}"}"""
                )
            )
        }
        return Result.success(user)
    }

    suspend fun updateFcmToken(uid: String, token: String) {
        val user = userDao.getUser(uid) ?: return
        userDao.insert(user.copy(fcmToken = token))
        api.updateFcmToken(uid, mapOf("token" to token))
    }
}