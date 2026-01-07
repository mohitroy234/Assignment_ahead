package com.example.demo.ui.screen.component

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demo.data.model.MenuItem

@Composable
fun SectionGrid(title: String, items: List<MenuItem>) {

    Text(title, fontSize = 14.sp, color = Color.Gray)

    Spacer(Modifier.height(6.dp))

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        userScrollEnabled = false,
        modifier = Modifier.heightIn(max = 500.dp)
    ) {
        items(items.size) { index ->
            DrawerGridItem(items[index])
        }
    }
}
