package com.example.skilllearn.ui.main.quiz

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.skilllearn.R
import com.example.skilllearn.databinding.FragmentResultBinding
import com.example.skilllearn.utils.SessionManager // Import SessionManager

class ResultFragment : Fragment(R.layout.fragment_result) {

            private lateinit var binding: FragmentResultBinding
            private lateinit var sessionManager: SessionManager

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentResultBinding.bind(view)
                        sessionManager = SessionManager(requireContext())

                        val score = arguments?.getInt("score") ?: 0
                        val totalQuestions = arguments?.getInt("total_questions") ?: 0
                        val courseId = arguments?.getString("course_id") ?: ""

                        binding.tvScore.text = "$score / $totalQuestions"

                        val percentage = if (totalQuestions > 0) (score.toFloat() / totalQuestions) * 100 else 0f
                        if (percentage >= 70) {
                                    binding.tvGreeting.text = "Great Job!"
                                    binding.ivIcon.setImageResource(android.R.drawable.star_big_on)
                        } else {
                                    binding.tvGreeting.text = "Keep Learning!"
                                    binding.ivIcon.setImageResource(android.R.drawable.ic_dialog_info)
                        }

                        // Save Marks
                        if (courseId.isNotEmpty()) {
                                    sessionManager.saveCourseScore(courseId, score, totalQuestions)
                        }

                        binding.btnFinish.setOnClickListener {
                                    findNavController().navigate(R.id.action_resultFragment_to_dashboardFragment)
                        }
            }
}
