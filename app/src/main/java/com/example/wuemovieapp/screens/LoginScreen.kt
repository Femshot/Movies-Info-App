package com.example.wuemovieapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wuemovieapp.R
import com.example.wuemovieapp.components.SocialIconPlaceholder
import com.example.wuemovieapp.ui.theme.WUEMovieAppTheme
import com.example.wuemovieapp.ui.theme.WueCardGrey
import com.example.wuemovieapp.ui.theme.WueDarkGrey
import com.example.wuemovieapp.ui.theme.WueYellow


@Composable
fun LoginScreen(
    textFieldValue: String,
    onValueChange: (String) -> Unit,
    textFieldLabel: String,
    buttonLabel: String,
    modifier: Modifier = Modifier,
    trailingIcon: @Composable (() -> Unit)? = null,
    hideText: Boolean = false,
    onButtonClick: () -> Unit = {},
    isError: Boolean = false
) {

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WueCardGrey)
    ) {
        // Upper Yellow Background Section
        Canvas(modifier = Modifier.fillMaxSize()) {
            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width, size.height * 0.45f)
                quadraticTo(
                    size.width * 0.5f, size.height * 0.55f,
                    0f, size.height * 0.45f
                )
                close()
            }
            drawPath(path, color = WueYellow)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(50.dp))

            Surface(
                modifier = Modifier.size(100.dp),
                shape = CircleShape,
                color = Color.Transparent,
                border = BorderStroke(8.dp, WueDarkGrey)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "WUE",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black,
                        color = WueCardGrey
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.9f)
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(16.dp),
                        spotColor = WueYellow
                    )
                ,
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = WueCardGrey),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            top = 24.dp,
                            bottom = 36.dp,
                            start = 12.dp,
                            end = 12.dp
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Top Section on Card
                    Column() {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Login", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            VerticalDivider(modifier = Modifier
                                .height(24.dp)
                                .width(1.dp), color = Color.Gray)
                            Text("Sign up", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        // Email Input
                        OutlinedTextField(
                            value = textFieldValue,
                            onValueChange = onValueChange,
                            singleLine = true,
                            label = {
                                Text(textFieldLabel, color = Color.LightGray)
                            },
                            trailingIcon = trailingIcon,
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Gray,
                                unfocusedBorderColor = Color.Gray,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                errorBorderColor = Color.Red,
                                errorTextColor = Color.White
                            ),
                            isError = isError,
                            visualTransformation = if (hideText) PasswordVisualTransformation() else VisualTransformation.None
                        )

                        TextButton(
                            onClick = { /* Handle Forget */ },
                            modifier = Modifier.align(Alignment.Start)
                        ) {
                            Text("Forget email?", color = WueYellow, fontSize = 14.sp)
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(onClick = { /* Handle Sign up */ }) {
                                Text("Sign up here", color = WueYellow)
                            }
                            Button(
                                onClick = onButtonClick,
                                colors = ButtonDefaults.buttonColors(containerColor = WueYellow),
                                shape = RoundedCornerShape(4.dp),
                                modifier = Modifier
                                    .width(140.dp)
                                    .height(48.dp)
                            ) {
                                Text(
                                    text = buttonLabel,
                                    color = WueCardGrey,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }

                    // Bottom section of Card
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Or connect with", color = Color.White)

                        Spacer(modifier = Modifier.height(24.dp))

                        // Social Icons Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            SocialIconPlaceholder(
                                Color.White,
                                R.drawable.facebook_icon,
                                R.string.facebook
                            )
                            SocialIconPlaceholder(
                                Color.White,
                                R.drawable.google_icon,
                                R.string.google
                            )
                            SocialIconPlaceholder(
                                Color.White,
                                R.drawable.twitter_icon,
                                R.string.twitter
                            )
                        }
                    }

                }
            }
        }
    }
}


@Preview
@Composable
private fun LoginScreenPreview() {
    WUEMovieAppTheme(
        dynamicColor = false
    ) {
        LoginScreen(
            textFieldValue = "",
            onValueChange = {},
            textFieldLabel = "Email",
            buttonLabel = "Next",
            modifier = Modifier.fillMaxSize()
        )
    }
}