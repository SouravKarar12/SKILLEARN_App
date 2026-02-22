package com.example.skilllearn.data.model

data class CourseDetails(
    val data: Details,
    val success: Boolean
)

data class Details(
            val _id: String,
            val level: String,
            val longDescription: String,
            val price: Int,
            val shortDescription: String,
            val thumbnail: String,
            val title: String
)
