package com.example.skilllearn.ui.main.courses

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.skilllearn.R
import com.example.skilllearn.data.local.AppDatabase
import com.example.skilllearn.data.model.Course
import com.example.skilllearn.data.remote.RetrofitClient
import com.example.skilllearn.data.repository.CourseRepository
import com.example.skilllearn.databinding.FragmentCourseListBinding
import com.example.skilllearn.myAdapter.CourseAdapter
import com.example.skilllearn.utils.SessionManager // Import this

class CourseListFragment : Fragment(R.layout.fragment_course_list) {

            private lateinit var binding: FragmentCourseListBinding
            private lateinit var viewModel: CourseViewModel
            private lateinit var adapter: CourseAdapter

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentCourseListBinding.bind(view)

                        // 1. Setup Dependencies
                        val database = AppDatabase.getDatabase(requireContext())

                        // FIX: Create SessionManager instance
                        val sessionManager = SessionManager(requireContext())

                        // FIX: Pass sessionManager to the Repository constructor
                        val repository = CourseRepository(RetrofitClient.api, database, sessionManager)

                        val factory = CourseViewModelFactory(repository)
                        viewModel = ViewModelProvider(this, factory)[CourseViewModel::class.java]

                        // 2. Setup RecyclerView
                        setupRecyclerView()

                        // 3. Setup Observers
                        setupObservers()

                        // 4. Setup Search
                        setupSearch()
            }

            private fun setupRecyclerView() {
                        adapter = CourseAdapter(emptyList()) { course ->
                                    val bundle = Bundle().apply {
                                                putString("course_id", course._id)
                                    }
                                    findNavController().navigate(R.id.action_courseListFragment_to_courseDetailFragment, bundle)
                        }

                        binding.rvCourses.apply {
                                    layoutManager = LinearLayoutManager(requireContext())
                                    this.adapter = this@CourseListFragment.adapter
                        }
            }

            private fun setupObservers() {
                        // Observe the Room Database
                        viewModel.courses.observe(viewLifecycleOwner) { entities ->
                                    Log.d("CourseListFragment", "Observer triggered. Entities count: ${entities.size}")

                                    if (entities.isEmpty()) {
                                                // Optional: Show empty state text view
                                    }

                                    val uiList = entities.map { entity ->
                                                Course(
                                                            _id = entity.id,
                                                            title = entity.title,
                                                            thumbnail = entity.thumbnail,
                                                            shortDescription = entity.shortDescription,
                                                            level = entity.level,
                                                            price = entity.price
                                                )
                                    }
                                    adapter.updateList(uiList)
                        }

                        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
                                    binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
                        }

                        viewModel.errorMessage.observe(viewLifecycleOwner) { msg ->
                                    if (msg != null) {
                                                Toast.makeText(requireContext(), msg, Toast.LENGTH_LONG).show()
                                    }
                        }
            }

            private fun setupSearch() {
                        binding.searchCourses.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
                                    override fun onQueryTextSubmit(query: String?): Boolean = false
                                    override fun onQueryTextChange(newText: String?): Boolean {
                                                filterList(newText)
                                                return true
                                    }
                        })
            }

            private fun filterList(query: String?) {
                        val fullList = viewModel.courses.value ?: return
                        val filtered = if (query.isNullOrEmpty()) {
                                    fullList
                        } else {
                                    fullList.filter { it.title.contains(query, ignoreCase = true) }
                        }

                        adapter.updateList(filtered.map {
                                    Course(it.id, it.title, it.thumbnail, it.shortDescription, it.level, it.price)
                        })
            }
}
