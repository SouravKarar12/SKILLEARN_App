package com.example.skilllearn.ui.auth.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.skilllearn.R
import com.example.skilllearn.databinding.FragmentLoginBinding
import com.example.skilllearn.ui.main.MainActivity

class LoginFragment : Fragment(R.layout.fragment_login) {

            private lateinit var binding: FragmentLoginBinding
            private val viewModel: LoginViewModel by viewModels()

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentLoginBinding.bind(view)

                        binding.btnLogin.setOnClickListener {
                                    viewModel.login(
                                                binding.etEmail.text.toString().trim(),
                                                binding.etPassword.text.toString().trim()
                                    )
                        }

                        binding.tvRegister.setOnClickListener {
                                    findNavController().navigate(R.id.action_login_to_register)
                        }

                        observeViewModel()
            }

            private fun observeViewModel() {
                        viewModel.loginState.observe(viewLifecycleOwner) { state ->
                                    when (state) {
                                                is LoginState.Loading -> binding.progressBar.visibility = View.VISIBLE
                                                is LoginState.Success -> {
                                                            binding.progressBar.visibility = View.GONE
                                                            startActivity(Intent(requireContext(), MainActivity::class.java))
                                                            requireActivity().finish()
                                                }
                                                is LoginState.Error -> {
                                                            binding.progressBar.visibility = View.GONE
                                                            Toast.makeText(requireContext(), state.message, Toast.LENGTH_SHORT).show()
                                                }
                                    }
                        }
            }
}
