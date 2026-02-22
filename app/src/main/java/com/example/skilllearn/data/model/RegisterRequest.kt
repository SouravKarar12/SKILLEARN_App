package com.example.skilllearn.data.model

data class RegisterRequest(
    val email: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val password: String
)
