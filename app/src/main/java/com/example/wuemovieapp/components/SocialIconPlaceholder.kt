package com.example.wuemovieapp.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp


@Composable
fun SocialIconPlaceholder(
    bgColor: Color,
    @DrawableRes iconRes: Int,
    @StringRes iconDescription: Int
) {
    Surface(
        modifier = Modifier.size(50.dp),
        shape = CircleShape,
        color = bgColor
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = stringResource(iconDescription),
            tint = Color.Unspecified
        )
    }
}