package com.example.wuemovieapp.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.example.wuemovieapp.R
import com.example.wuemovieapp.screens.LoginScreen
import com.example.wuemovieapp.screens.LoginViewModel


fun NavGraphBuilder.loginNavGraph(navController: NavController) {
    navigation(
        startDestination = "Login_Email",
        route = "Login"
    ) {
        composable("Login_Email") {
            val viewModel = it.sharedViewmodel<LoginViewModel>(navController)

            LoginScreen(
                textFieldValue = viewModel.email,
                onValueChange = viewModel::onEmailChange,
                textFieldLabel = "Email",
                buttonLabel = "Next",
                isError = viewModel.isError,
                onButtonClick = {
                    viewModel.onNextClick {
                        navController.navigate("Login_Password")
                    }
                }
            )
        }
        composable("Login_Password") {
            val viewModel = it.sharedViewmodel<LoginViewModel>(navController)

            LoginScreen(
                textFieldValue = viewModel.password,
                onValueChange = viewModel::onPasswordChange,
                textFieldLabel = "Password",
                buttonLabel = "Login",
                hideText = viewModel.hideText,
                isError = viewModel.isError,
                onButtonClick = {
                    viewModel.onLoginClick {
                        navController.navigate("Main"){
                            popUpTo("Login") {
                                inclusive = true
                            }
                        }
                    }

                },
                trailingIcon = {
                    IconButton(onClick = viewModel::onHideTextChange) {
                        Icon(
                            painter = painterResource(
                                if (viewModel.hideText) R.drawable.visibility_eye else R.drawable.visibility_off_eye
                            ),
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                }
            )
        }
    }
}

