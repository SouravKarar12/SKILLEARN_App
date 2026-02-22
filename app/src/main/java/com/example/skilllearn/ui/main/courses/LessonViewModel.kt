package com.example.skilllearn.ui.main.courses

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skilllearn.data.model.Lesson
import com.example.skilllearn.data.repository.LessonRepository
import com.example.skilllearn.utils.Resource
import kotlinx.coroutines.launch

class LessonViewModel(private val repository: LessonRepository) : ViewModel() {

            private val _lessons = MutableLiveData<Resource<List<Lesson>>>()
            val lessons: LiveData<Resource<List<Lesson>>> = _lessons

            fun fetchLessons(courseId: String) {
                        viewModelScope.launch {
                                    repository.getLessons(courseId).collect { result ->
                                                _lessons.value = result
                                    }
                        }
            }
}
