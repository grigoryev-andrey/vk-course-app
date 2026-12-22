package com.example.vkcourseapp.presentation.appslist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vkcourseapp.domain.AppsItem
import com.example.vkcourseapp.presentation.theme.SecondaryTextColor

@Composable
fun AppsListContent(apps: List<AppsItem>, onAppClick: (AppsItem) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Подборка для вас",
            modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 4.dp),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF24202D)
        )
        Text(
            text = "${apps.size} приложений для повседневных задач",
            modifier = Modifier.padding(start = 20.dp, bottom = 14.dp),
            fontSize = 14.sp,
            color = SecondaryTextColor
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items = apps, key = { it.id }) { app ->
                AppsListItem(app = app, onClick = { onAppClick(app) })
            }
        }
    }
}