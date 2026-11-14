package com.example.matuleuikit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.uikit.components.AppTabBar
import com.example.uikit.components.TabItem
import com.example.uikit.components.tabCatalog
import com.example.uikit.components.tabHome
import com.example.uikit.components.tabProfile
import com.example.uikit.components.tabProjects
import com.example.uikit.ui.MatuleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MatuleTheme {
                var selectedTab by remember { mutableStateOf(0) }
                val tabs = listOf(
                    TabItem("Главная", tabHome),
                    TabItem("Каталог", tabCatalog),
                    TabItem("Проекты", tabProjects),
                    TabItem("Профиль", tabProfile)
                )
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.White,
                    bottomBar = {
                        AppTabBar(
                            items = tabs,
                            selectedIndex = selectedTab,
                            onSelect = { selectedTab = it }
                        )
                    }
                ) { innerPadding ->
                    UiKitDemo(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
