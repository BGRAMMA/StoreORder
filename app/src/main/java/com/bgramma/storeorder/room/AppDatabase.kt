package com.bgramma.storeorder.room

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [CartModel::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun cartDao(): CartDao
}