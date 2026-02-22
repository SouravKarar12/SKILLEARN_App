package com.example.skilllearn.ui.main.quiz

import androidx.lifecycle.*
import com.example.skilllearn.data.model.Quiz
import com.example.skilllearn.data.repository.QuizRepository
import com.example.skilllearn.utils.Resource
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class QuizViewModel(
            private val repository: QuizRepository
) : ViewModel() {

            private val _quizState = MutableLiveData<Resource<List<Quiz>>>()
            val quizState: LiveData<Resource<List<Quiz>>> = _quizState

            fun fetchAllQuizzes(lessonIds: List<String>) {
                        viewModelScope.launch {
                                    _quizState.value = Resource.Loading()

                                    try {
                                                val requests = lessonIds.map { lessonId ->
                                                            async { repository.getQuizByLesson(lessonId) }
                                                }

                                                val result = requests.flatMap { it.await() }

                                                _quizState.value = Resource.Success(result)
                                    } catch (e: Exception) {
                                                _quizState.value = Resource.Error(e.message ?: "Failed to load quiz")
                                    }
                        }
            }
}
