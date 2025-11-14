package com.example.highwayxpress.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query

/**
 * ----------------------------------------------------------------------
 *  USER & SYNC ENTITIES + DAO DEFINITIONS
 * ----------------------------------------------------------------------
 */

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val uid: String,
    val email: String,
    val role: String,               // "driver" or "customer"
    val displayName: String?,
    val encryptedPwd: String?,      // null for SSO users
    val fcmToken: String?           // for push notifications
)

@Entity(tableName = "sync_queue")
data class SyncAction(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val endpoint: String,           // e.g. "/orders"
    val method: String,             // POST / PUT / DELETE
    val payload: String             // JSON string
)

/** ----------------------  USER DAO  ---------------------- */
@Dao
interface UserDao {

    @Query("SELECT * FROM users WHERE uid = :uid")
    suspend fun getUser(uid: String): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: UserEntity)

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getCurrentUser(): UserEntity?
}

/** ----------------------  SYNC DAO  ---------------------- */
@Dao
interface SyncDao {

    @Insert
    suspend fun enqueue(action: SyncAction)

    @Query("SELECT * FROM sync_queue")
    suspend fun pending(): List<SyncAction>

    @Delete
    suspend fun delete(action: SyncAction)
}