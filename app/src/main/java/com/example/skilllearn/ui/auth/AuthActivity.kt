package com.example.skilllearn.ui.auth

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import com.example.skilllearn.R
import com.example.skilllearn.databinding.ActivityAuthBinding
import com.example.skilllearn.utils.SessionManager

class AuthActivity : AppCompatActivity() {

            private lateinit var binding: ActivityAuthBinding
            private lateinit var sessionManager: SessionManager

            override fun onCreate(savedInstanceState: Bundle?) {
                        super.onCreate(savedInstanceState)

                        binding = ActivityAuthBinding.inflate(layoutInflater)
                        setContentView(binding.root)
                        sessionManager = SessionManager(this)

                        setupNavigation()
            }

            private fun setupNavigation() {
                        val navHostFragment =
                                    supportFragmentManager.findFragmentById(R.id.authNavHostFragment)
                                            as NavHostFragment

                        val navController = navHostFragment.navController

                        // Always start auth flow from Login screen
                        val navGraph = navController.navInflater.inflate(R.navigation.auth_nav_graph)
                        navGraph.setStartDestination(R.id.loginFragment)
                        navController.graph = navGraph
            }
}
