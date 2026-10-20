package com.example.vkcourseapp.presentation.appslist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vkcourseapp.AppDto
import com.example.vkcourseapp.AppsApi

private val AccentColor = Color(0xFF6750A4)
private val ScreenColor = Color(0xFFF7F5FC)
private val SecondaryTextColor = Color(0xFF77717F)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppsListScreen(
    onAppClick: (AppDto) -> Unit
) {
    val apps = remember {
        AppsApi.getSimilarApps()
    }

    Scaffold(
        containerColor = ScreenColor,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "AppSpace",
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Похожие приложения",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                },
                navigationIcon = {
                    Box(
                        modifier = Modifier
                            .padding(start = 16.dp, end = 12.dp)
                            .size(42.dp)
                            .clip(RoundedCornerShape(13.dp))
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "A",
                            color = AccentColor,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AccentColor,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Text(
                text = "Подборка для вас",
                modifier = Modifier.padding(
                    start = 20.dp,
                    top = 20.dp,
                    bottom = 4.dp
                ),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF24202D)
            )

            Text(
                text = "${apps.size} приложений для повседневных задач",
                modifier = Modifier.padding(
                    start = 20.dp,
                    bottom = 14.dp
                ),
                fontSize = 14.sp,
                color = SecondaryTextColor
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 20.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = apps,
                    key = { it.id }
                ) { app ->

                    AppsListItem(
                        app = app,
                        onClick = {
                            onAppClick(app)
                        }
                    )
                }
            }
        }
    }
}