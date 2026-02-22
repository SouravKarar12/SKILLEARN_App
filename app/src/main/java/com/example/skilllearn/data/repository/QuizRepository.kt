package com.example.skilllearn.data.repository

import com.example.skilllearn.data.model.Quiz
import com.example.skilllearn.data.remote.ApiService

class QuizRepository(private val api: ApiService) {

            suspend fun getQuizByLesson(lessonId: String): List<Quiz> {
                        return api.getQuizByLesson(lessonId)
            }
}
