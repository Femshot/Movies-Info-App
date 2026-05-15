package com.example.wuemovieapp.components

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource


@Composable
fun CustomIconButton(
    @DrawableRes iconResId: Int,
    iconDescription: String,
    modifier: Modifier = Modifier,
    onCLick: () -> Unit = {}
) {
    IconButton(
        onClick = onCLick,
    ) {
        Icon(
            painter = painterResource( iconResId ),
            contentDescription = iconDescription,
            tint = Color.White
        )
    }
}