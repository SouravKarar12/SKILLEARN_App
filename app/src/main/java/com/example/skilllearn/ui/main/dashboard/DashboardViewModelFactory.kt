package com.example.skilllearn.ui.main.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.skilllearn.utils.SessionManager

class DashboardViewModelFactory(private val sessionManager: SessionManager) : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
                                    @Suppress("UNCHECKED_CAST")
                                    return DashboardViewModel(sessionManager) as T
                        }
                        throw IllegalArgumentException("Unknown ViewModel class")
            }
}