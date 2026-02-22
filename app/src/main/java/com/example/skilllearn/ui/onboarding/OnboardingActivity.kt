package com.example.skilllearn.ui.onboarding

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.skilllearn.R
import com.example.skilllearn.data.model.OnboardingItem
import com.example.skilllearn.databinding.ActivityOnboardingBinding
import com.example.skilllearn.myAdapter.OnboardingAdapter
import com.example.skilllearn.ui.auth.AuthActivity
import com.example.skilllearn.ui.main.MainActivity
import com.example.skilllearn.utils.SessionManager
import com.google.android.material.tabs.TabLayoutMediator

class OnboardingActivity : AppCompatActivity() {

            private lateinit var binding: ActivityOnboardingBinding
            private lateinit var onboardingAdapter: OnboardingAdapter
            private lateinit var sessionManager: SessionManager

            override fun onCreate(savedInstanceState: Bundle?) {
                        super.onCreate(savedInstanceState)

                        binding  = ActivityOnboardingBinding.inflate(layoutInflater)
                        setContentView(binding.root)

                        sessionManager = SessionManager(this)

                        if (sessionManager.isOnboardingCompleted()) {
                                    if (sessionManager.isLoggedIn()) {
                                                startActivity(Intent(this, MainActivity::class.java))
                                    } else {
                                                startActivity(Intent(this, AuthActivity::class.java))
                                    }
                                    finish()
                                    return
                        }

                        setupOnboardingItems()
                        setupClickListeners()
            }

            private fun setupOnboardingItems() {
                        val onboardingItems = listOf(
                                    OnboardingItem(
                                                title = "Explore Courses",
                                                description = "Browse our extensive library and enroll in courses that boost your skills.",
                                                imageRes = R.drawable.ic_books
                                    ),
                                    OnboardingItem(
                                                title = "Video Lessons",
                                                description = "Learn on the go with seamless video streaming for every chapter.",
                                                imageRes = R.drawable.ic_videos
                                    ),
                                    OnboardingItem(
                                                title = "Take Quizzes",
                                                description = "Challenge yourself with quizzes to ensure you've mastered the topic.",
                                                imageRes = R.drawable.ic_quiz
                                    ),
                                    OnboardingItem(
                                                title = "Track Progress",
                                                description = "Monitor your scores and see your growth journey on your dashboard.",
                                                imageRes = R.drawable.ic_progress
                                    )
                        )

                        onboardingAdapter = OnboardingAdapter(onboardingItems)
                        binding.viewPager.adapter = onboardingAdapter

                        TabLayoutMediator(binding.tabLayout, binding.viewPager) { _, _ -> }.attach()

                        // Apply custom dot view with spacing (Ensure layout exists)
                        for (i in 0 until binding.tabLayout.tabCount) {
                                    binding.tabLayout.getTabAt(i)?.setCustomView(R.layout.tab_dot)
                        }

                        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                                    override fun onPageSelected(position: Int) {
                                                super.onPageSelected(position)
                                                if (position == onboardingItems.size - 1) {
                                                            binding.btnNext.text = "GET STARTED"
                                                } else {
                                                            binding.btnNext.text = "NEXT"
                                                }
                                    }
                        })
            }

            private fun setupClickListeners() {
                        binding.btnNext.setOnClickListener {
                                    if (binding.viewPager.currentItem + 1 < onboardingAdapter.itemCount) {
                                                binding.viewPager.currentItem += 1
                                    } else {
                                                sessionManager.setOnboardingCompleted()
                                                if (sessionManager.isLoggedIn()) {
                                                            startActivity(Intent(this, MainActivity::class.java))
                                                } else {
                                                            startActivity(Intent(this, AuthActivity::class.java))
                                                }
                                                finish()
                                    }
                        }
            }
}
