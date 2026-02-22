package com.example.skilllearn.ui.main.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.skilllearn.data.repository.QuizRepository

class QuizViewModelFactory(private val repository: QuizRepository ): ViewModelProvider.Factory {

            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return QuizViewModel(repository) as T
            }
}
