package com.example.skilllearn.ui.main.progress

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.skilllearn.R
import com.example.skilllearn.data.model.ProgressItem
import com.example.skilllearn.databinding.FragmentProgressBinding
import com.example.skilllearn.myAdapter.ProgressAdapter
import com.example.skilllearn.utils.SessionManager

class ProgressFragment : Fragment(R.layout.fragment_progress) {

            private lateinit var binding: FragmentProgressBinding
            private lateinit var adapter: ProgressAdapter
            private lateinit var sessionManager: SessionManager

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentProgressBinding.bind(view)
                        sessionManager = SessionManager(requireContext())

                        setupRecyclerView()
            }

            override fun onResume() {
                        super.onResume()
                        // We load data in onResume so it updates immediately if we come back from a quiz
                        loadProgressData()
            }

            private fun setupRecyclerView() {
                        adapter = ProgressAdapter(emptyList())
                        binding.rvProgress.layoutManager = LinearLayoutManager(requireContext())
                        binding.rvProgress.adapter = adapter
            }

            private fun loadProgressData() {
                        // 1. Get list of enrolled courses (ID + Title) from SharedPrefs
                        val enrolledCourses = sessionManager.getEnrolledCourses()

                        if (enrolledCourses.isEmpty()) {
                                    binding.tvEmptyState.visibility = View.VISIBLE
                                    binding.rvProgress.visibility = View.GONE
                        } else {
                                    binding.tvEmptyState.visibility = View.GONE
                                    binding.rvProgress.visibility = View.VISIBLE

                                    // 2. Map them to ProgressItem by fetching the score for each
                                    val displayList = enrolledCourses.map { course ->
                                                val score = sessionManager.fetchCourseScore(course.courseId)

                                                ProgressItem(
                                                            courseId = course.courseId,
                                                            courseName = course.title,
                                                            score = score // e.g., "8/10" or "Not attempted"
                                                )
                                    }

                                    // 3. Update Adapter
                                    adapter.submitList(displayList)
                        }
            }
}
