package com.example.laba8_mobprinew

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.laba8_mobprinew.ui.theme.Laba8_mobprinewTheme
import com.example.laba8_mobprinew.ui.theme.NotesScreen
import com.example.laba8_mobprinew.ui.theme.Task
import com.example.laba8_mobprinew.ui.theme.ThemeMode
import com.example.laba8_mobprinew.ui.theme.TopAppBar


class MainActivity : ComponentActivity() {
    //создаем пустой список обьектов типа Task
    val list = mutableListOf<Task>()

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            //определяем на каком устройстве запускают приложение
            val windowSizeClass = calculateWindowSizeClass(this)
            //сохраняю текущую тему, и меняем при клике
            var themeMode by remember { mutableStateOf(ThemeMode.System) }

            Laba8_mobprinewTheme(themeMode = themeMode) {
                Scaffold(
                    floatingActionButton = {FloatingActionButton(onClick = { /* ... */ }, Modifier.minimumInteractiveComponentSize()) {
                        Icon(Icons.Default.Add, contentDescription = "Добавить заметку")  // без параметров использовать FAB не получится, тк я использую старую версию материала3
                    }},
                    topBar = {
                        TopAppBar(
                            themeMode = themeMode,
                            onThemeModeChange = { themeMode = it },
                            windowSizeClass = windowSizeClass
                        )
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NotesScreen(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        list = list,
                        windowSizeClass = windowSizeClass
                    )
                }
            }
        }
    }
}