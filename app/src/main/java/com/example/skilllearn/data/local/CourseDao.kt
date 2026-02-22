package com.example.skilllearn.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CourseDao {
            @Query("SELECT * FROM courses")
            fun getAllCourses(): Flow<List<CourseEntity>>

            @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
            suspend fun insertCourses(courses: List<CourseEntity>)

            @Query("DELETE FROM courses")
            suspend fun deleteAll()
}