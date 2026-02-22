package com.example.skilllearn.data.model

data class ProgressItem(
            val courseId: String,
            val courseName: String,
            val score: String // Holds values like "8/10" or "Not attempted"
)