package com.example.jadwalku.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.jadwalku.data.dao.JadwalDao
import com.example.jadwalku.data.entity.Jadwal

@Database(entities = [Jadwal::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun jadwalDao(): JadwalDao

    companion object {
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            if (instance == null) {
                instance =
                    Room.databaseBuilder(context, AppDatabase::class.java, "jadwalku-database")
                        .fallbackToDestructiveMigration(false)
                        .allowMainThreadQueries()
                        .build()
            }

            return instance!!
        }
    }

}