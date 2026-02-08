package com.example.laba8_mobprinew.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

//функция будет выбирать компановку в зависимости от того какой экран по ширине
@Composable
fun NotesScreen(
    modifier: Modifier = Modifier,
    list: MutableList<Task>,
    windowSizeClass: WindowSizeClass
) {
    val horizontalPadding = when (windowSizeClass.widthSizeClass)
    {
        WindowWidthSizeClass.Compact -> 8.dp
        WindowWidthSizeClass.Medium -> 16.dp
        WindowWidthSizeClass.Expanded -> 24.dp
        else -> 8.dp
    }

    val cardPadding = when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact -> 8.dp
        WindowWidthSizeClass.Medium -> 12.dp
        WindowWidthSizeClass.Expanded -> 16.dp
        else -> 8.dp
    }

    val contentPadding = when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact -> 16.dp
        WindowWidthSizeClass.Medium -> 20.dp

        WindowWidthSizeClass.Expanded -> 24.dp
        else -> 16.dp
    }

    when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Expanded -> {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = modifier,
                contentPadding = PaddingValues(horizontal = horizontalPadding),
                horizontalArrangement = Arrangement.spacedBy(cardPadding),

                verticalArrangement = Arrangement.spacedBy(cardPadding)
            ) {
                items(list) { item ->
                    TaskCard(
                        item = item,
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = contentPadding
                    )
                }
            }
        }

        WindowWidthSizeClass.Medium -> {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = modifier,
                contentPadding = PaddingValues(horizontal = horizontalPadding),

                horizontalArrangement = Arrangement.spacedBy(cardPadding),
                verticalArrangement = Arrangement.spacedBy(cardPadding)
            ) {
                items(list) { item ->
                    TaskCard(
                        item = item,
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = contentPadding
                    )
                }
            }
        }

        else -> {
            LazyColumn(
                modifier = modifier,
                contentPadding = PaddingValues(

                    horizontal = horizontalPadding,
                    vertical = cardPadding
                ),
                verticalArrangement = Arrangement.spacedBy(cardPadding)
            ) {
                items(list) { item ->
                    TaskCard(
                        item = item,
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = contentPadding
                    )
                }
            }
        }
    }
}