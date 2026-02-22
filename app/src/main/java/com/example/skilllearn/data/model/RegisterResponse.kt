package com.example.skilllearn.data.model

data class RegisterResponse(
            val message: String,
            val data: Data
)

data class Data(
            val _id: String,
            val email: String,
            val firstName: String,
            val lastName: String,
            val password: String,
)
