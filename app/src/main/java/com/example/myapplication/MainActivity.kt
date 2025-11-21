package com.example.playstoreui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// =====================
// Dữ liệu mẫu
// =====================
data class AppItem(
    val name: String,
    val developer: String
)

data class AppCategory(
    val title: String,
    val apps: List<AppItem>
)

// =====================
// MainActivity
// =====================
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val categories = listOf(
            AppCategory(
                "Recommended for You",
                listOf(
                    AppItem("Cool App 1", "Dev A"),
                    AppItem("Cool App 2", "Dev B"),
                    AppItem("Cool App 3", "Dev C")
                )
            ),
            AppCategory(
                "Top Charts",
                listOf(
                    AppItem("Top App 1", "Dev X"),
                    AppItem("Top App 2", "Dev Y"),
                    AppItem("Top App 3", "Dev Z")
                )
            ),
            AppCategory(
                "New Releases",
                listOf(
                    AppItem("New App 1", "Dev L"),
                    AppItem("New App 2", "Dev M"),
                    AppItem("New App 3", "Dev N")
                )
            )
        )

        setContent {
            PlayStoreUI(categories)
        }
    }
}

// =====================
// Giao diện Compose
// =====================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayStoreUI(categories: List<AppCategory>) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Play Store", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF6200EE))
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(categories) { category ->
                CategoryRow(category)
            }
        }
    }
}

@Composable
fun CategoryRow(category: AppCategory) {
    Column(modifier = Modifier.padding(8.dp)) {
        Text(
            text = category.title,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.padding(start = 8.dp, bottom = 4.dp)
        )

        LazyRow {
            items(category.apps) { app ->
                AppCard(app)
            }
        }
    }
}

@Composable
fun AppCard(app: AppItem) {
    Column(
        modifier = Modifier
            .width(140.dp)
            .padding(8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFE0E0E0))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Hình minh họa app (placeholder)
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.Gray)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(app.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(app.developer, fontSize = 12.sp, color = Color.DarkGray)
    }
}
