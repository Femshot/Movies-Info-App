package com.example.wuemovieapp.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

const val EMAIL = "femi@walure.com"
const val PASSWORD = "123456"

class LoginViewModel: ViewModel() {
    var email by  mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var hideText by mutableStateOf(false)
        private set

    var isError by mutableStateOf(false)

    fun onEmailChange(newEmail: String) {
        email = newEmail
    }

    fun onPasswordChange(newPassword: String) {
        password = newPassword
    }

    fun onHideTextChange() {
        hideText = !hideText
    }

    fun onLoginClick(onValidateLogin: () -> Unit) {
        isError = password != PASSWORD
        if (!isError) {
            onValidateLogin()
        }
    }

    fun onNextClick(onValidateNext: () -> Unit) {
        isError = email != EMAIL
        if (!isError) {
            onValidateNext()
        }
    }

}