package com.example.skilllearn.data.repository

import androidx.room.withTransaction
import com.example.skilllearn.data.local.AppDatabase
import com.example.skilllearn.data.local.CourseEntity
import com.example.skilllearn.data.model.CourseDetails
import com.example.skilllearn.data.remote.ApiService
import com.example.skilllearn.utils.Resource
import com.example.skilllearn.utils.SessionManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

class CourseRepository(
            private val api: ApiService,
            private val database: AppDatabase,
            private val sessionManager: SessionManager
) {
            private val courseDao = database.courseDao()
            val allCourses = courseDao.getAllCourses()

            suspend fun refreshCourses() {
                        // Removed redundant try-catch. If an error happens, it will propagate automatically.
                        val response = api.getCourses()
                        val apiCourses = response.docs

                        val entities = apiCourses.map { dto ->
                                    CourseEntity(
                                                id = dto._id,
                                                title = dto.title,
                                                thumbnail = dto.thumbnail ?: "https://via.placeholder.com/300x200.png?text=Course",
                                                shortDescription = dto.shortDescription ?: "No description available for this course.",
                                                level = dto.level ?: "Beginner",
                                                price = dto.price?.toString() ?: "Free"
                                    )
                        }

                        database.withTransaction {
                                    if (entities.isNotEmpty()) {
                                                courseDao.deleteAll()
                                                courseDao.insertCourses(entities)
                                    }
                        }
            }

            fun getCourseDetails(courseId: String): Flow<Resource<CourseDetails>> = flow {
                        emit(Resource.Loading())
                        try {
                                    val response = api.getCourseDetails(courseId)
                                    emit(Resource.Success(response))
                        } catch (e: HttpException) {
                                    emit(Resource.Error(e.message ?: "An unexpected error occurred"))
                        } catch (_: IOException) { // FIX: Renamed 'e' to '_' to silence warning
                                    emit(Resource.Error("Couldn't reach server. Check your internet connection."))
                        }
            }

            fun enrollInCourse(courseId: String, title: String, thumbnail: String) {
                        sessionManager.saveEnrolledCourse(courseId, title, thumbnail)
            }

            fun checkIfEnrolled(courseId: String): Boolean {
                        return sessionManager.isCourseEnrolled(courseId)
            }
}