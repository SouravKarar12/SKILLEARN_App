package com.example.skilllearn.ui.main.courses

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.skilllearn.R
import com.example.skilllearn.databinding.FragmentMyCourseBinding
import com.example.skilllearn.myAdapter.MyCourseAdapter
import com.example.skilllearn.utils.SessionManager

class MyCourseFragment : Fragment(R.layout.fragment_my_course) {

            private lateinit var binding: FragmentMyCourseBinding
            private lateinit var sessionManager: SessionManager
            private lateinit var adapter: MyCourseAdapter

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentMyCourseBinding.bind(view)

                        // 1. Initialize SessionManager
                        sessionManager = SessionManager(requireContext())

                        // 2. Setup RecyclerView
                        setupRecyclerView()

                        // 3. Load Data from SharedPreferences
                        loadEnrolledCourses()
            }

            private fun setupRecyclerView() {
                        // Initialize Adapter with an empty list initially
                        // The lambda handles the click event: Navigate to LessonList
                        adapter = MyCourseAdapter(emptyList()) { courseId ->
                                    val bundle = Bundle().apply {
                                                putString("course_id", courseId)
                                    }
                                    findNavController().navigate(R.id.action_myCourseFragment_to_lessonListFragment, bundle)
                        }

                        binding.rvEnrolledCourses.apply {
                                    layoutManager = LinearLayoutManager(requireContext())
                                    this.adapter = this@MyCourseFragment.adapter
                        }
            }

            private fun loadEnrolledCourses() {
                        // Fetch list from SessionManager
                        val courseList = sessionManager.getEnrolledCourses()

                        // Handle Empty State
                        if (courseList.isEmpty()) {
                                    binding.tvEmptyState.visibility = View.VISIBLE
                                    binding.rvEnrolledCourses.visibility = View.GONE
                        } else {
                                    binding.tvEmptyState.visibility = View.GONE
                                    binding.rvEnrolledCourses.visibility = View.VISIBLE

                                    // Update Adapter
                                    adapter.submitList(courseList)
                        }
            }
}
