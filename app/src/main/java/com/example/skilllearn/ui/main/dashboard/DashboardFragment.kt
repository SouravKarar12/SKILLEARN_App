package com.example.skilllearn.ui.main.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController // Import this
import com.example.skilllearn.R
import com.example.skilllearn.databinding.FragmentDashboardBinding
import com.example.skilllearn.ui.auth.AuthActivity
import com.example.skilllearn.utils.SessionManager

class DashboardFragment : Fragment(R.layout.fragment_dashboard) {

            private lateinit var binding: FragmentDashboardBinding
            private lateinit var viewModel: DashboardViewModel

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentDashboardBinding.bind(view)

                        val sessionManager = SessionManager(requireContext())
                        val factory = DashboardViewModelFactory(sessionManager)
                        viewModel = ViewModelProvider(this, factory)[DashboardViewModel::class.java]

                        setupUI()
                        setupObservers()
                        setupClickListeners()
            }

            private fun setupUI() {
                        // Safe call (?.) just in case name is null
                        binding.tvSubtitle.text = "${viewModel.getUserName() ?: "Student"}"
            }

            private fun setupObservers() {
                        viewModel.logoutEvent.observe(viewLifecycleOwner) { isLoggedOut ->
                                    if (isLoggedOut) {
                                                navigateToAuth()
                                    }
                        }
            }

            private fun setupClickListeners() {
                        // 1. Browse Courses
                        binding.cardCourseList.setOnClickListener {
                                    findNavController().navigate(R.id.action_dashboardFragment_to_courseListFragment)
                        }

                        // 2. My Courses (NEW ADDITION)
                        binding.cardMyCourses.setOnClickListener {
                                    findNavController().navigate(R.id.action_dashboardFragment_to_myCourseFragment)
                        }

                        // 3. Check Progress
                        binding.cardCheckProgress.setOnClickListener {
                                    findNavController().navigate(R.id.action_dashboardFragment_to_progressFragment)
                        }

                        // 4. Logout
                        binding.cardLogout.setOnClickListener {
                                    viewModel.performLogout()
                        }
            }

            private fun navigateToAuth() {
                        val intent = Intent(requireContext(), AuthActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
            }
}