package com.example.skilllearn.data.repository

import com.example.skilllearn.data.model.*
import com.example.skilllearn.data.remote.RetrofitClient

class AuthRepository {

            private val api = RetrofitClient.api

            suspend fun login(request: LoginRequest): LoginResponse {
                        return api.login(request)
            }

            suspend fun register(request: RegisterRequest): RegisterResponse {
                        return api.register(request)
            }
}
