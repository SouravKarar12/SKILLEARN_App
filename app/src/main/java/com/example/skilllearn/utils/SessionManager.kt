package com.example.skilllearn.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

// A simple data class for the SharedPreference list
data class LocalEnrolledCourse(
            val courseId: String,
            val title: String,
            val thumbnail: String
)

class SessionManager(context: Context) {

            private val prefs: SharedPreferences =
                        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            private val gson = Gson()

            companion object {
                        private const val PREF_NAME = "skilllearn_prefs"

                        // Auth Keys
                        private const val KEY_TOKEN = "auth_token"
                        private const val KEY_FULL_NAME = "full_name"
                        private const val KEY_CURRENT_EMAIL = "current_user_email" // NEW: To track who is logged in
                        private const val KEY_ONBOARDING_DONE = "onboarding_done"

                        // Data Keys Prefixes
                        private const val PREFIX_ENROLLED = "enrolled_"
                        private const val PREFIX_SCORE = "score_"
            }

            /* ---------------- AUTH ---------------- */

            fun saveAuthToken(token: String) {
                        prefs.edit().putString(KEY_TOKEN, token).apply()
            }

            fun fetchAuthToken(): String? {
                        return prefs.getString(KEY_TOKEN, null)
            }

            // UPDATED: Save Email along with Name
            fun saveUserSession(fullName: String, email: String) {
                        val editor = prefs.edit()
                        editor.putString(KEY_FULL_NAME, fullName)
                        editor.putString(KEY_CURRENT_EMAIL, email)
                        editor.apply()
            }

            fun fetchUserFullName(): String? {
                        return prefs.getString(KEY_FULL_NAME, null)
            }

            // Helper to get current email for keys
            private fun getCurrentEmail(): String {
                        return prefs.getString(KEY_CURRENT_EMAIL, "") ?: ""
            }

            fun isLoggedIn(): Boolean {
                        return fetchAuthToken() != null
            }

            /* ---------------- ONBOARDING ---------------- */

            fun setOnboardingCompleted() {
                        prefs.edit().putBoolean(KEY_ONBOARDING_DONE, true).apply()
            }

            fun isOnboardingCompleted(): Boolean {
                        return prefs.getBoolean(KEY_ONBOARDING_DONE, false)
            }

            /* ---------------- QUIZ PROGRESS (User Specific) ---------------- */

            fun saveCourseScore(courseId: String, score: Int, total: Int) {
                        val email = getCurrentEmail()
                        if (email.isEmpty()) return

                        // Key example: "score_john@mail.com_course123"
                        val key = "${PREFIX_SCORE}${email}_${courseId}"
                        val scoreString = "$score/$total"

                        prefs.edit().putString(key, scoreString).apply()
            }

            fun fetchCourseScore(courseId: String): String {
                        val email = getCurrentEmail()
                        if (email.isEmpty()) return "Not attempted"

                        val key = "${PREFIX_SCORE}${email}_${courseId}"
                        return prefs.getString(key, "Not attempted") ?: "Not attempted"
            }

            /* ---------------- ENROLLMENT MANAGEMENT (User Specific) ---------------- */

            fun saveEnrolledCourse(courseId: String, title: String, thumbnail: String) {
                        val email = getCurrentEmail()
                        if (email.isEmpty()) return

                        val currentList = getEnrolledCourses().toMutableList()

                        // Avoid duplicates
                        if (currentList.none { it.courseId == courseId }) {
                                    currentList.add(LocalEnrolledCourse(courseId, title, thumbnail))

                                    val jsonString = gson.toJson(currentList)

                                    // Key example: "enrolled_john@mail.com"
                                    val key = "$PREFIX_ENROLLED$email"
                                    prefs.edit().putString(key, jsonString).apply()
                        }
            }

            fun getEnrolledCourses(): List<LocalEnrolledCourse> {
                        val email = getCurrentEmail()
                        if (email.isEmpty()) return emptyList()

                        val key = "$PREFIX_ENROLLED$email"
                        val jsonString = prefs.getString(key, null) ?: return emptyList()

                        val type = object : TypeToken<List<LocalEnrolledCourse>>() {}.type
                        return gson.fromJson(jsonString, type)
            }

            fun isCourseEnrolled(courseId: String): Boolean {
                        val list = getEnrolledCourses()
                        return list.any { it.courseId == courseId }
            }

            /* ---------------- LOGOUT ---------------- */

            fun logout() {
                        // IMPORTANT: Only remove Auth details.
                        // Do NOT clear() the whole file, or we lose the saved courses/scores.
                        prefs.edit()
                                    .remove(KEY_TOKEN)
                                    .remove(KEY_FULL_NAME)
                                    .remove(KEY_CURRENT_EMAIL)
                                    .apply()
            }
}