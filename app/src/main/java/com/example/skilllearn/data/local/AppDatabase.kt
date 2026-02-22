package com.example.skilllearn.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.skilllearn.data.local.CourseDao
import com.example.skilllearn.data.local.CourseEntity

@Database(entities = [CourseEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
            abstract fun courseDao(): CourseDao

            companion object {
                        @Volatile private var instance: AppDatabase? = null
                        fun getDatabase(context: Context): AppDatabase =
                                    instance ?: synchronized(this) {
                                                instance ?: Room.databaseBuilder(
                                                            context.applicationContext, AppDatabase::class.java, "skilllearn_db"
                                                ).build().also { instance = it }
                                    }
            }
}