package com.example.wuemovieapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    selected: Int,
    onTabSelected: (Int) -> Unit,
    headers: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .background(Color.Black)
    ) {
        Text(
            text = "WUE",
            style = MaterialTheme.typography.titleLarge,
            color = Color.Yellow
        )
        Spacer(modifier = Modifier.height(20.dp))

        PrimaryScrollableTabRow(
            selectedTabIndex = selected,
            modifier = Modifier.fillMaxWidth(),
            containerColor = Color.Transparent,
            indicator = {
                TabRowDefaults.PrimaryIndicator(
                    color = Color.Yellow,
                    width = 40.dp,
                    modifier = Modifier
                        .tabIndicatorOffset(
                            selectedTabIndex = selected,
                            matchContentSize = true
                        )
                )
            }
        ) {
            headers.forEachIndexed { index, title ->
                Tab(
                    selected = selected == index,
                    onClick = { onTabSelected(index) },
                    selectedContentColor = Color.Yellow,
                    unselectedContentColor = Color.White
                ) {
                    Text(
                        text = title
                    )
                }
            }
        }
    }
}