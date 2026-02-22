package com.example.skilllearn.ui.auth.register

import android.app.Application
import androidx.lifecycle.*
import com.example.skilllearn.data.model.RegisterRequest
import com.example.skilllearn.data.repository.AuthRepository
import com.example.skilllearn.utils.SessionManager
import kotlinx.coroutines.launch
import org.json.JSONObject
import retrofit2.HttpException
import java.io.IOException

class RegisterViewModel(application: Application) : AndroidViewModel(application) {

            private val repository = AuthRepository()
            // We don't need SessionManager here because we aren't saving the session yet.

            // State for navigation
            private val _registerState = MutableLiveData<Boolean>()
            val registerState: LiveData<Boolean> = _registerState

            // State for Progress Bar
            private val _isLoading = MutableLiveData<Boolean>()
            val isLoading: LiveData<Boolean> = _isLoading

            // State for Error Toasts
            private val _errorMessage = MutableLiveData<String?>()
            val errorMessage: LiveData<String?> = _errorMessage

            fun register(
                        first: String,
                        last: String,
                        email: String,
                        phone: String,
                        password: String
            ) {
                        // Basic Validation
                        if (first.isBlank() || last.isBlank() || email.isBlank() || password.isBlank()) {
                                    _errorMessage.value = "Please fill in all fields"
                                    return
                        }

                        viewModelScope.launch {
                                    _isLoading.value = true // Show Progress Bar
                                    _errorMessage.value = null // Clear previous errors

                                    try {
                                                val request = RegisterRequest(email, first, last, phone, password)

                                                // 1. Call API
                                                // We don't need the response value because there is no token to save.
                                                repository.register(request)

                                                // 2. Success!
                                                // Just trigger navigation to the Login screen.
                                                // The user will log in there, and THAT is where we save the session.
                                                _registerState.value = true

                                    } catch (e: HttpException) {
                                                // Handle specific server errors (like "Email already exists")
                                                val errorBody = e.response()?.errorBody()?.string()
                                                val message = try {
                                                            JSONObject(errorBody!!).getString("message")
                                                } catch (jsonException: Exception) {
                                                            "Registration failed: ${e.message()}"
                                                }
                                                _errorMessage.value = message
                                                _registerState.value = false

                                    } catch (e: IOException) {
                                                _errorMessage.value = "No internet connection"
                                                _registerState.value = false
                                    } catch (e: Exception) {
                                                _registerState.value = false
                                                _errorMessage.value = e.message ?: "Registration failed. Please try again."
                                    } finally {
                                                _isLoading.value = false // Hide Progress Bar
                                    }
                        }
            }
}
