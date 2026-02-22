package com.example.skilllearn.ui.auth.login

import android.app.Application
import androidx.lifecycle.*
import com.example.skilllearn.data.model.LoginRequest
import com.example.skilllearn.data.repository.AuthRepository
import com.example.skilllearn.utils.SessionManager
import kotlinx.coroutines.launch
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException

// This state class is fine here
sealed class LoginState {
            object Loading : LoginState()
            object Success : LoginState()
            data class Error(val message: String) : LoginState()
}

class LoginViewModel(application: Application) : AndroidViewModel(application) {

            private val repository = AuthRepository()
            private val sessionManager = SessionManager(application)

            private val _loginState = MutableLiveData<LoginState>()
            val loginState: LiveData<LoginState> = _loginState

            fun login(email: String, password: String) {
                        if (email.isEmpty() || password.isEmpty()) {
                                    _loginState.value = LoginState.Error("All fields required")
                                    return
                        }

                        viewModelScope.launch {
                                    _loginState.value = LoginState.Loading
                                    try {
                                                val response = repository.login(LoginRequest(email, password))

                                                // 1. Save Token
                                                sessionManager.saveAuthToken(response.token)

                                                // 2. Save User Info AND Email (Crucial for per-user data)
                                                sessionManager.saveUserSession(
                                                            "${response.user.firstName} ${response.user.lastName}",
                                                            response.user.email
                                                )

                                                _loginState.value = LoginState.Success

                                    } catch (e: HttpException) {
                                                // IMPROVEMENT: Extract specific error from server response
                                                val errorBody = e.response()?.errorBody()?.string()
                                                val message = try {
                                                            JSONObject(errorBody!!).getString("message")
                                                } catch (jsonException: Exception) {
                                                            "Invalid credentials"
                                                }
                                                _loginState.value = LoginState.Error(message)

                                    } catch (e: IOException) {
                                                // IMPROVEMENT: Handle no internet
                                                _loginState.value = LoginState.Error("No internet connection")

                                    } catch (e: Exception) {
                                                // Fallback
                                                _loginState.value = LoginState.Error("Something went wrong. Please try again.")
                                    }
                        }
            }
}
