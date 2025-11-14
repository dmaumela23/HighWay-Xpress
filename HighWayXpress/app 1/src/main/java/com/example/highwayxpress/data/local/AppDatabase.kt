package com.example.highwayxpress.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * ----------------------------------------------------------------------
 *  ROOM DATABASE – aggregates the DAOs
 * ----------------------------------------------------------------------
 */
@Database(
    entities = [UserEntity::class, SyncAction::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun syncDao(): SyncDao
}