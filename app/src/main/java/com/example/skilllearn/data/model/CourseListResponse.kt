package com.example.skilllearn.data.model

import com.google.gson.annotations.SerializedName

// 1. The wrapper matching the root JSON object
data class CourseListResponse(
            val docs: List<CourseDto>,
            val totalDocs: Int,
            val limit: Int,
            val page: Int,
            val totalPages: Int
)

// 2. The item matching the object inside "docs"
// Note: We make missing fields nullable (?) to prevent crashes
data class CourseDto(
            val _id: String,
            val title: String,
            val price: Int?,         // JSON sends Int, not String
            val thumbnail: String?,  // Missing in JSON
            val shortDescription: String?, // Missing in JSON
            val level: String?       // Missing in JSON
)
