package com.example.vkcourseapp.presentation.appdetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vkcourseapp.data.AppRepositoryImpl
import com.example.vkcourseapp.domain.AppsItem
import com.example.vkcourseapp.presentation.appslist.AppsListItem

@Composable
fun ShowcaseSection(
    onAppClick: (AppsItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val repository = remember { AppRepositoryImpl() }

    val apps by produceState(initialValue = emptyList()) {
        value = repository.getAppsList().take(9)
    }

    val pagerState = rememberPagerState(
        pageCount = { 3 }
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
    ) {
        Text(
            text = "Витрина",
            modifier = Modifier.padding(
                start = 20.dp,
                top = 16.dp,
                bottom = 4.dp
            ),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF24202D)
        )

        Text(
            text = "Рекомендуем попробовать",
            modifier = Modifier.padding(
                start = 20.dp,
                bottom = 12.dp
            ),
            fontSize = 14.sp,
            color = Color(0xFF77717F)
        )

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth(),
            pageSpacing = 12.dp,
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) { page ->

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val pageApps = apps.drop(page * 3).take(3)

                pageApps.forEach { app ->
                    AppsListItem(
                        app = app,
                        onClick = {
                            onAppClick(app)
                        }
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(3) { index ->
                Text(
                    text = if (pagerState.currentPage == index) "●" else "○",
                    color = Color(0xFF6750A4),
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }
    }
}