package com.example.skilllearn.data.model

data class Quiz(
            val _id: String,
            val lesson: String,
            val question: String,
            val options: List<String>,
            val correctAnswer: Int,


            // Helper field for UI state (not from API)
            // 0 = Option 1, 1 = Option 2, etc. -1 = None
            var selectedOptionIndex: Int = -1
)
