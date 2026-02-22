package com.example.skilllearn.ui.main.courses

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.skilllearn.R
import com.example.skilllearn.data.local.AppDatabase
import com.example.skilllearn.data.model.Details
import com.example.skilllearn.data.remote.RetrofitClient
import com.example.skilllearn.data.repository.CourseRepository
import com.example.skilllearn.databinding.FragmentCourseDetailBinding
import com.example.skilllearn.utils.Resource
import com.example.skilllearn.utils.SessionManager

class CourseDetailFragment : Fragment() {

            private var _binding: FragmentCourseDetailBinding? = null
            private val binding get() = _binding!!

            private var courseId: String? = null
            private var currentCourseDetails: Details? = null

            private lateinit var viewModel: CourseViewModel
            private lateinit var sessionManager: SessionManager

            override fun onCreateView(
                        inflater: LayoutInflater, container: ViewGroup?,
                        savedInstanceState: Bundle?
            ): View {
                        _binding = FragmentCourseDetailBinding.inflate(inflater, container, false)
                        return binding.root
            }

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)

                        // Setup Dependencies
                        val apiService = RetrofitClient.api
                        val database = AppDatabase.getDatabase(requireContext())
                        sessionManager = SessionManager(requireContext())

                        val repository = CourseRepository(apiService, database, sessionManager)
                        val factory = CourseViewModelFactory(repository)
                        viewModel = ViewModelProvider(this, factory)[CourseViewModel::class.java]

                        courseId = arguments?.getString("course_id")

                        if (courseId != null) {
                                    viewModel.fetchCourseDetails(courseId!!)
                        } else {
                                    Toast.makeText(context, "Error: Course ID missing", Toast.LENGTH_SHORT).show()
                                    findNavController().navigateUp()
                        }

                        setupObservers()
                        setupListeners()
            }

            private fun setupObservers() {
                        viewModel.courseDetails.observe(viewLifecycleOwner) { resource ->
                                    when (resource) {
                                                is Resource.Loading -> {
                                                            // NEW: Show Progress Bar
                                                            binding.progressBar.visibility = View.VISIBLE
                                                            binding.btnEnroll.isEnabled = false
                                                }
                                                is Resource.Success -> {
                                                            // NEW: Hide Progress Bar
                                                            binding.progressBar.visibility = View.GONE
                                                            binding.btnEnroll.isEnabled = true

                                                            resource.data?.let { response ->
                                                                        if(response.success) {
                                                                                    currentCourseDetails = response.data
                                                                                    bindCourseData(response.data)
                                                                        }
                                                            }
                                                }
                                                is Resource.Error -> {
                                                            // NEW: Hide Progress Bar
                                                            binding.progressBar.visibility = View.GONE
                                                            binding.btnEnroll.isEnabled = true
                                                            Toast.makeText(context, resource.message, Toast.LENGTH_LONG).show()
                                                }
                                    }
                        }
            }

            private fun bindCourseData(details: Details) {
                        binding.apply {
                                    tvTitle.text = details.title
                                    tvLevel.text = details.level
                                    tvPrice.text = "Rs.${details.price}"
                                    tvShortDescription.text = details.shortDescription
                                    tvLongDescription.text = details.longDescription

                                    Glide.with(this@CourseDetailFragment)
                                                .load(details.thumbnail)
                                                .into(imgCourse)
                        }
            }

            private fun setupListeners() {
                        // NEW: Back to Dashboard Logic
                        binding.btnBackToDashboard.setOnClickListener {
                                    findNavController().navigate(R.id.action_courseDetailFragment_to_dashboardFragment)
                        }

                        // NEW: Enroll Logic
                        binding.btnEnroll.setOnClickListener {
                                    currentCourseDetails?.let { details ->
                                                // 1. Save to SharedPreferences (ID, Title, Thumbnail)
                                                sessionManager.saveEnrolledCourse(
                                                            details._id,
                                                            details.title,
                                                            details.thumbnail ?: ""
                                                )

                                                // 2. Show exact Toast
                                                Toast.makeText(requireContext(), "User Enrolled", Toast.LENGTH_SHORT).show()

                                    } ?: run {
                                                Toast.makeText(context, "Course details not loaded yet", Toast.LENGTH_SHORT).show()
                                    }
                        }
            }

            override fun onDestroyView() {
                        super.onDestroyView()
                        _binding = null
            }
}
