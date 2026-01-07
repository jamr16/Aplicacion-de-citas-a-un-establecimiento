package com.example.juani.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class LoginViewModel : ViewModel() {

    private val demoUsers = mapOf(
        "admin@demo.com" to "admin",
        "provider@demo.com" to "provider",
        "client@demo.com" to "client"
    )

    private val demoPassword = "123456"

    private val _role = MutableStateFlow<String?>(null)
    val role: StateFlow<String?> = _role

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun login(email: String, password: String) {
        val expectedRole = demoUsers[email]
        if (expectedRole != null && password == demoPassword) {
            _role.value = expectedRole
            _error.value = null
        } else {
            _role.value = null
            _error.value = "Credenciales incorrectas o usuario no registrado."
        }
    }

    fun reset() {
        _role.value = null
        _error.value = null
    }
}
