package com.example.demo

import android.app.Notification
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.demo.data.model.ApiState
import com.example.demo.data.model.MenuItem
import com.example.demo.data.model.NavigationResponse
import com.example.demo.data.model.ResultData
import com.example.demo.data.repository.ApiService
import com.example.demo.data.repository.NavigationRepository
import com.example.demo.ui.screen.component.DrawerHeader
import com.example.demo.ui.screen.component.RateUsButton
import com.example.demo.ui.screen.component.SectionGrid
import com.example.demo.ui.screen.component.SignOutButton
import com.example.demo.ui.screen.component.ProfileSection
import com.example.demo.ui.theme.DemoTheme
import com.example.demo.ui.viewmodel.MainViewModel
import com.example.demo.ui.viewmodel.factory.NavigationVMFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DrawerScreen(Modifier.fillMaxSize(),innerPadding)
                }
            }
        }
    }
}

@Composable
fun DrawerScreen(
    modifier: Modifier,
    paddingValues: PaddingValues,
    viewModel: MainViewModel = viewModel(
    factory = NavigationVMFactory()
)) {

    val state by viewModel.uiState.collectAsState()

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        when (state) {

            is ApiState.Loading -> {
                CircularProgressIndicator()
            }

            is ApiState.Error -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Failed to load menu")
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Please check your internet connection",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            is ApiState.Success -> {
                val data = (state as ApiState.Success).data
                AppDrawerUI(paddingValues, data)
            }
        }
    }
}

@Composable
fun AppDrawerUI(
    paddingValues: PaddingValues,
    data: ResultData
) {
    var showAllApps by remember { mutableStateOf(false) }

    val (apps, helpItems) = splitMenus(data.menus)

    val rateUs = data.menus.firstOrNull {item ->
        item.label.equals("Rate Us", ignoreCase = true)
    }

    val signOut = data.menus.firstOrNull {item ->
        item.label.equals("Sign Out", ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .width(320.dp)
            .background(Color.LightGray)
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
    ) {

        DrawerHeader()

        Spacer(Modifier.height(12.dp))

        data.let {
            ProfileSection(it.title,it.user_photo, it.cover_photo)

            Spacer(Modifier.height(12.dp))

            SectionGrid(
                title = "",
                items = data.menus.filter { item -> item.label == "Messages" || item.label == "Notifications" }
            )

            Spacer(Modifier.height(12.dp))

            apps.let {
                SectionGrid(
                    title = "Apps",
                    items = if (showAllApps) it.filter { item -> item.label != "Messages" && item.label != "Notifications" } else it.filter { item -> item.label != "Messages" && item.label != "Notifications" }
                        .take(4)
                )

                if (apps.size > 4) {
                    TextButton(
                        onClick = { showAllApps = !showAllApps },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (showAllApps) "See Less" else "See More")
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            helpItems.let {
                SectionGrid(
                    title = "Help More",
                    items = it.filter { item ->
                        !item.label.equals("Rate Us", ignoreCase = true) &&
                                !item.label.equals("Sign Out", ignoreCase = true)
                    }
                )

                Spacer(Modifier.height(12.dp))


                RateUsButton(rateUs)
                SignOutButton(signOut)
            }
        }
    }
}

fun splitMenus(menus: List<MenuItem>): Pair<List<MenuItem>, List<MenuItem>> {

    val appsIndex = menus.indexOfFirst { it.type == 0 && it.label == "APPS" }
    val helpIndex = menus.indexOfFirst { it.type == 0 && it.label == "HELP & MORE" }

    val apps = menus.subList(appsIndex + 1, helpIndex)
        .filter { it.type == 1 }

    val help = menus.subList(helpIndex + 1, menus.size - 2)
        .filter { it.type == 1 }

    return Pair(apps, help)
}
