package com.example.skilllearn.data.remote

import com.example.skilllearn.data.model.*
import retrofit2.http.*

interface ApiService {

            // LOGIN
            @POST("api/login")
            suspend fun login(
                        @Body request: LoginRequest
            ): LoginResponse

            // REGISTER
            @POST("api/register")
            suspend fun register(
                        @Body request: RegisterRequest
            ): RegisterResponse

@GET("api/courses")
suspend fun getCourses(): CourseListResponse

            // GET COURSE DETAILS
            @GET("api/courses/{courseId}")
            suspend fun getCourseDetails(
                        @Path("courseId") courseId: String
            ): CourseDetails

            // GET LESSONS BY COURSE
            @GET("api/lessons/course/{courseId}")
            suspend fun getLessonsByCourse(
                        @Path("courseId") courseId: String
            ): List<Lesson>

            // GET QUIZ BY LESSON
            @GET("api/quiz/lesson/{lessonId}")
            suspend fun getQuizByLesson(
                        @Path("lessonId") lessonId: String
            ): List<Quiz>
}
