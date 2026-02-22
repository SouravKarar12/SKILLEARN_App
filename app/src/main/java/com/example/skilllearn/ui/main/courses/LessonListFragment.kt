package com.example.skilllearn.ui.main.courses

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.skilllearn.R
import com.example.skilllearn.data.remote.RetrofitClient
import com.example.skilllearn.data.repository.LessonRepository
import com.example.skilllearn.databinding.FragmentLessonListBinding
import com.example.skilllearn.myAdapter.LessonAdapter
import com.example.skilllearn.utils.Resource

class LessonListFragment : Fragment(R.layout.fragment_lesson_list) {

            private lateinit var binding: FragmentLessonListBinding
            private lateinit var viewModel: LessonViewModel
            private lateinit var adapter: LessonAdapter

            // ExoPlayer
            private var exoPlayer: ExoPlayer? = null

            // Args
            private var courseId: String? = null

            // NEW: Store lesson IDs for quiz
            private var lessonIds: List<String> = emptyList()

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentLessonListBinding.bind(view)

                        // Get courseId
                        courseId = arguments?.getString("course_id")
                        if (courseId.isNullOrBlank()) {
                                    Toast.makeText(requireContext(), "Error: Course ID missing", Toast.LENGTH_SHORT).show()
                                    findNavController().navigateUp()
                                    return
                        }

                        setupViewModel()
                        setupPlayer()
                        setupRecyclerView()
                        setupObservers()
                        setupListeners()

                        // Fetch lessons
                        viewModel.fetchLessons(courseId!!)
            }

            private fun setupViewModel() {
                        val repository = LessonRepository(RetrofitClient.api)
                        val factory = LessonViewModelFactory(repository)
                        viewModel = ViewModelProvider(this, factory)[LessonViewModel::class.java]
            }

            private fun setupPlayer() {
                        exoPlayer = ExoPlayer.Builder(requireContext()).build()
                        binding.playerView.player = exoPlayer
            }

            private fun setupRecyclerView() {
                        adapter = LessonAdapter(emptyList()) { videoUrl ->
                                    playVideo(videoUrl)
                        }

                        binding.rvLessons.apply {
                                    layoutManager = LinearLayoutManager(requireContext())
                                    adapter = this@LessonListFragment.adapter
                        }
            }

            private fun setupObservers() {
                        viewModel.lessons.observe(viewLifecycleOwner) { resource ->
                                    when (resource) {
                                                is Resource.Loading -> {
                                                            binding.progressBar.visibility = View.VISIBLE
                                                }

                                                is Resource.Success -> {
                                                            binding.progressBar.visibility = View.GONE

                                                            resource.data?.let { lessons ->
                                                                        val sortedLessons = lessons.sortedBy { it.order }

                                                                        adapter.updateList(sortedLessons)

                                                                        // SAVE lesson IDs for quiz
                                                                        lessonIds = sortedLessons.map { it._id }

                                                                        // Auto-play first lesson
                                                                        if (sortedLessons.isNotEmpty()) {
                                                                                    playVideo(sortedLessons[0].videoUrl)
                                                                        }
                                                            }
                                                }

                                                is Resource.Error -> {
                                                            binding.progressBar.visibility = View.GONE
                                                            Toast.makeText(
                                                                        requireContext(),
                                                                        resource.message ?: "Something went wrong",
                                                                        Toast.LENGTH_LONG
                                                            ).show()
                                                }
                                    }
                        }
            }

            private fun setupListeners() {
                        binding.btnStartQuiz.setOnClickListener {
                                    if (lessonIds.isEmpty()) {
                                                Toast.makeText(
                                                            requireContext(),
                                                            "No lessons available for quiz",
                                                            Toast.LENGTH_SHORT
                                                ).show()
                                                return@setOnClickListener
                                    }

                                    val bundle = Bundle().apply {
                                                putStringArray("lesson_ids", lessonIds.toTypedArray())
                                                putString("course_id", courseId)
                                    }

                                    findNavController().navigate(R.id.action_lessonListFragment_to_quizFragment, bundle)
                        }
            }

            private fun playVideo(url: String) {
                        if (url.isBlank()) {
                                    Toast.makeText(requireContext(), "Invalid video URL", Toast.LENGTH_SHORT).show()
                                    return
                        }

                        exoPlayer?.stop()

                        val mediaItem = MediaItem.fromUri(url)
                        exoPlayer?.setMediaItem(mediaItem)
                        exoPlayer?.prepare()
                        exoPlayer?.playWhenReady = true
            }

            // ExoPlayer lifecycle handling

            override fun onPause() {
                        super.onPause()
                        exoPlayer?.pause()
            }

            override fun onStop() {
                        super.onStop()
                        exoPlayer?.pause()
            }

            override fun onDestroyView() {
                        super.onDestroyView()
                        exoPlayer?.release()
                        exoPlayer = null
            }
}
