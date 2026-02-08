package com.example.laba8_mobprinew.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

//функция - карточка с описанием, шрифтом который масштабируется и текстом
@Composable
fun TaskCard(

    item: Task,
    modifier: Modifier = Modifier,
    contentPadding: Dp = 16.dp
) {



    Card(
        modifier = modifier
            .clickable { /* клик и действие по нему*/ }
            .semantics { contentDescription = "Заметка: ${item.title}" }
            .padding(contentPadding)
    ) {





        Column {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}