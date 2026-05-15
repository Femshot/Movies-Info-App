package com.example.wuemovieapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.wuemovieapp.R
import com.example.wuemovieapp.ui.theme.WueYellow


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    selected: Int,
    onTabSelected: (Int) -> Unit,
    headers: List<String>,
    modifier: Modifier = Modifier,
    searchComponent: @Composable () -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .background(Color.Black)
            .statusBarsPadding()
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        ) {
            Text(
                text = "WUE",
                style = MaterialTheme.typography.titleLarge,
                color = WueYellow,
                modifier = Modifier.padding(start = 4.dp)
            )

            Icon(
                imageVector = ImageVector.vectorResource(id = R.drawable.notifications_icon),
                contentDescription = "Notifications",
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        PrimaryScrollableTabRow(
            selectedTabIndex = selected,
            modifier = Modifier.fillMaxWidth(),
            containerColor = Color.Transparent,
            indicator = {
                TabRowDefaults.PrimaryIndicator(
                    color = WueYellow,
                    width = 100.dp,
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
                    selectedContentColor = WueYellow,
                    unselectedContentColor = Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp)
                ) {
                    Text(
                        text = title
                    )
                }
            }
        }

        if (selected != 0) {
            Spacer(modifier = Modifier.height(12.dp))
            searchComponent()
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}