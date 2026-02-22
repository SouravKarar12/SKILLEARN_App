package com.example.skilllearn.ui.main

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.findNavController
import com.example.skilllearn.R
import com.example.skilllearn.databinding.ActivityMainBinding
import com.example.skilllearn.databinding.ActivityOnboardingBinding

class MainActivity : AppCompatActivity() {

            private lateinit var binding: ActivityMainBinding

            override fun onCreate(savedInstanceState: Bundle?) {
                        super.onCreate(savedInstanceState)

                        binding = ActivityMainBinding.inflate(layoutInflater)

                        setContentView(binding.root)

            }

            override fun onSupportNavigateUp(): Boolean {
                        return findNavController(R.id.nav_host_fragment).navigateUp()
            }
}
