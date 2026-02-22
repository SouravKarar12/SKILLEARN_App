package com.example.skilllearn.ui.main.courses

import android.util.Log
import androidx.lifecycle.*
import com.example.skilllearn.data.model.CourseDetails
import com.example.skilllearn.data.local.CourseEntity
import com.example.skilllearn.data.repository.CourseRepository
import com.example.skilllearn.utils.Resource
import kotlinx.coroutines.launch

class CourseViewModel(private val repository: CourseRepository) : ViewModel() {

            // 1. Observe the Database (Source of Truth)
            val courses: LiveData<List<CourseEntity>> = repository.allCourses.asLiveData()

            private val _isLoading = MutableLiveData<Boolean>()
            val isLoading: LiveData<Boolean> get() = _isLoading

            private val _errorMessage = MutableLiveData<String?>()
            val errorMessage: LiveData<String?> get() = _errorMessage

            // Course Details LiveData
            private val _courseDetails = MutableLiveData<Resource<CourseDetails>>()
            val courseDetails: LiveData<Resource<CourseDetails>> = _courseDetails

            private val _enrollmentStatus = MutableLiveData<Boolean>()
            val enrollmentStatus: LiveData<Boolean> = _enrollmentStatus

            private val _isAlreadyEnrolled = MutableLiveData<Boolean>()
            val isAlreadyEnrolled: LiveData<Boolean> = _isAlreadyEnrolled

            init {
                        refreshData()
            }

            fun refreshData() {
                        viewModelScope.launch {
                                    _isLoading.value = true
                                    try {
                                                // This triggers the API call -> Inserts into DB -> Updates 'courses' LiveData automatically
                                                repository.refreshCourses()
                                                _errorMessage.value = null
                                    } catch (e: Exception) {
                                                // LOG THE ACTUAL ERROR TO SEE IT IN LOGCAT
                                                Log.e("CourseViewModel", "Error fetching courses", e)

                                                _errorMessage.value = "Error: ${e.message}. Showing cached data."
                                    } finally {
                                                _isLoading.value = false
                                    }
                        }
            }

            // ... (Keep existing fetchCourseDetails, enrollCourse, etc.) ...
            fun fetchCourseDetails(courseId: String) {
                        viewModelScope.launch {
                                    // Check Session Manager
                                    val enrolled = repository.checkIfEnrolled(courseId)
                                    _isAlreadyEnrolled.value = enrolled

                                    // Fetch API details
                                    repository.getCourseDetails(courseId).collect { result ->
                                                _courseDetails.value = result
                                    }
                        }
            }

            fun enrollCourse(courseId: String, title: String, thumbnail: String) {
                        viewModelScope.launch {
                                    repository.enrollInCourse(courseId, title, thumbnail)
                                    _enrollmentStatus.value = true
                                    _isAlreadyEnrolled.value = true
                        }
            }

            fun resetEnrollmentStatus() {
                        _enrollmentStatus.value = false
            }
}