package com.example.skilllearn.ui.main.quiz

import android.content.Intent // Or Navigation Component import
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.skilllearn.R
import com.example.skilllearn.data.remote.RetrofitClient
import com.example.skilllearn.data.repository.QuizRepository
import com.example.skilllearn.databinding.FragmentQuizBinding
import com.example.skilllearn.myAdapter.QuizAdapter
import com.example.skilllearn.utils.Resource

class QuizFragment : Fragment(R.layout.fragment_quiz) {

            private lateinit var binding: FragmentQuizBinding
            private lateinit var viewModel: QuizViewModel
            private lateinit var adapter: QuizAdapter
            private var courseId: String = ""

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentQuizBinding.bind(view)

                        // Retrieve arguments
                        val lessonIds = requireArguments().getStringArray("lesson_ids")?.toList() ?: emptyList()
                        // We need courseId to save the progress later
                        courseId = arguments?.getString("course_id") ?: "unknown_course"

                        setupViewModel()
                        setupRecyclerView()
                        observeQuiz()

                        if(lessonIds.isNotEmpty()) {
                                    viewModel.fetchAllQuizzes(lessonIds)
                        }
            }

            private fun setupViewModel() {
                        val repository = QuizRepository(RetrofitClient.api)
                        val factory = QuizViewModelFactory(repository)
                        viewModel = ViewModelProvider(this, factory)[QuizViewModel::class.java]
            }

            private fun setupRecyclerView() {
                        // Initialize Adapter with the Callback for Navigation
                        adapter = QuizAdapter(emptyList()) { score, totalQuestions ->
                                    navigateToResult(score, totalQuestions)
                        }

                        binding.rvQuizQuestions.layoutManager = LinearLayoutManager(requireContext())
                        binding.rvQuizQuestions.adapter = adapter
            }

            private fun observeQuiz() {
                        viewModel.quizState.observe(viewLifecycleOwner) { resource ->
                                    when (resource) {
                                                is Resource.Loading -> binding.progressBar.visibility = View.VISIBLE
                                                is Resource.Success -> {
                                                            binding.progressBar.visibility = View.GONE
                                                            adapter.submitList(resource.data ?: emptyList())
                                                }
                                                is Resource.Error -> {
                                                            binding.progressBar.visibility = View.GONE
                                                            Toast.makeText(context, resource.message, Toast.LENGTH_LONG).show()
                                                }
                                    }
                        }
            }

            private fun navigateToResult(score: Int, totalQuestions: Int) {
                        // Use Navigation Component to navigate to ResultFragment
                        val bundle = Bundle().apply {
                                    putInt("score", score)
                                    putInt("total_questions", totalQuestions)
                                    putString("course_id", courseId)
                        }

                        // Navigate using the ID defined in nav_graph
                        findNavController().navigate(R.id.action_quizFragment_to_resultFragment, bundle)
            }
}