package com.example.laba8_mobprinew.ui.theme

import android.content.res.Configuration
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import com.example.laba8_mobprinew.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    windowSizeClass: WindowSizeClass
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    androidx.compose.material3.TopAppBar(
        title = {
            //Подбираю заголовок в зависимости от экрана и ориентации
            Text(
                text = stringResource(R.string.notes_title),
                style = when {
                    isLandscape && windowSizeClass.widthSizeClass == WindowWidthSizeClass.Expanded ->
                        MaterialTheme.typography.headlineLarge


                    windowSizeClass.widthSizeClass == WindowWidthSizeClass.Expanded ->
                        MaterialTheme.typography.headlineMedium


                    windowSizeClass.widthSizeClass == WindowWidthSizeClass.Medium ->
                        MaterialTheme.typography.titleLarge
                    else -> MaterialTheme.typography.titleMedium
                }
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,

            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        actions = {
            IconButton(onClick = { /* нажатие для поиска */ }) {
                Icon(Icons.Default.Search, contentDescription = null)
            }
            //это кнопка для переключения темы  светлая, темная, затем системная
            IconButton(onClick = {
                val newMode = when (themeMode) {
                    ThemeMode.System -> ThemeMode.Light

                    ThemeMode.Light -> ThemeMode.Dark

                    ThemeMode.Dark -> ThemeMode.System
                }
                onThemeModeChange(newMode)
            }) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Переключить тему"
                )
            }
        }
    )
}