package com.example.posttest4_2300018015

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.posttest4_2300018015.KTPDao

@Database(entities = [KTP::class], version = 1, exportSchema = false)
abstract class DatabaseKTP : RoomDatabase() {
    abstract fun ktpdao(): KTPDao

    companion object {
        @Volatile
        private var INSTANCE: DatabaseKTP? = null

        fun getDatabase(context: Context): DatabaseKTP {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseKTP::class.java,
                    "db_ktp"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}