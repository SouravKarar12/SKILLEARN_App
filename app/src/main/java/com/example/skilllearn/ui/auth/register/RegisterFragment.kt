package com.example.skilllearn.ui.auth.register

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.MotionEvent
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.skilllearn.R
import com.example.skilllearn.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment(R.layout.fragment_register) {

            private lateinit var binding: FragmentRegisterBinding
            private val viewModel: RegisterViewModel by viewModels()

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentRegisterBinding.bind(view)

                        setupClickListeners()
                        observeViewModel()
            }

            private fun setupClickListeners() {
                        binding.btnRegister.setOnClickListener {
                                    val firstName = binding.etFirstName.text.toString().trim()
                                    val lastName = binding.etLastName.text.toString().trim()
                                    val email = binding.etEmail.text.toString().trim()
                                    val phone = binding.etPhone.text.toString().trim()
                                    val password = binding.etPassword.text.toString().trim()

                                    viewModel.register(firstName, lastName, email, phone, password)
                        }
                        binding.tvAlreadyAccount.setOnClickListener {
                                    findNavController().navigate(R.id.action_register_to_login)
                        }
            }

            private fun observeViewModel() {
                        // 1. Observe Navigation Success
                        viewModel.registerState.observe(viewLifecycleOwner) { isSuccess ->
                                    if (isSuccess) {
                                                Toast.makeText(requireContext(), "Registration successful", Toast.LENGTH_SHORT).show()
                                                findNavController().navigate(R.id.action_register_to_login)
                                    }
                        }

                        // 2. Observe Loading State (Show/Hide Progress Bar)
                        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
                                    if (isLoading) {
                                                binding.progressBar.visibility = View.VISIBLE
                                                binding.btnRegister.isEnabled = false
                                                binding.btnRegister.text = "Creating Account..."
                                    } else {
                                                binding.progressBar.visibility = View.GONE
                                                binding.btnRegister.isEnabled = true
                                                binding.btnRegister.text = "Register"
                                    }
                        }

                        // 3. Observe Error Messages
                        viewModel.errorMessage.observe(viewLifecycleOwner) { msg ->
                                    if (!msg.isNullOrEmpty()) {
                                                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                                    }
                        }
            }
}
