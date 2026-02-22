package com.example.skilllearn.ui.main.courses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.skilllearn.data.repository.CourseRepository

class CourseViewModelFactory(private val repository: CourseRepository) : ViewModelProvider.Factory {

            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        // Check if the ViewModel we are asking for is CourseViewModel
                        if (modelClass.isAssignableFrom(CourseViewModel::class.java)) {
                                    @Suppress("UNCHECKED_CAST")
                                    return CourseViewModel(repository) as T
                        }
                        throw IllegalArgumentException("Unknown ViewModel class")
            }
}
