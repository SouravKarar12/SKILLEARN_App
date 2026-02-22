package com.example.skilllearn.ui.main.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.skilllearn.utils.SessionManager

class DashboardViewModel(private val sessionManager: SessionManager) : ViewModel() {

            private val _logoutEvent = MutableLiveData<Boolean>()
            val logoutEvent: LiveData<Boolean> get() = _logoutEvent

            fun performLogout() {
                        sessionManager.logout()
                        _logoutEvent.value = true
            }

            fun getUserName(): String? = sessionManager.fetchUserFullName()
}
