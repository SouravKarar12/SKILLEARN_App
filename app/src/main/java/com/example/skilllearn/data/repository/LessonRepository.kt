package com.example.skilllearn.data.repository

import com.example.skilllearn.data.model.Lesson
import com.example.skilllearn.data.remote.ApiService
import com.example.skilllearn.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class LessonRepository(private val api: ApiService) {

            fun getLessons(courseId: String): Flow<Resource<List<Lesson>>> = flow {
                        emit(Resource.Loading())
                        try {
                                    val response = api.getLessonsByCourse(courseId)
                                    emit(Resource.Success(response))
                        } catch (e: HttpException) {
                                    emit(Resource.Error(e.message ?: "An unexpected error occurred"))
                        } catch (e: IOException) {
                                    emit(Resource.Error("Couldn't reach server. Check your internet connection."))
                        } catch (e: Exception) {
                                    emit(Resource.Error("Error: ${e.message}"))
                        }
            }
}
