package com.example.skilllearn.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class CourseEntity(
            @PrimaryKey val id: String,
            val title: String,
            val thumbnail: String,
            val shortDescription: String,
            val level: String,
            val price: String
)