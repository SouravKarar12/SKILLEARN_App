package com.example.skilllearn.data.model

data class LoginResponse(
            val message: String,
            val token: String,
            val user: User
)

data class User(
            val email: String,
            val firstName: String,
            val lastName: String,
            val phone: String,
)
