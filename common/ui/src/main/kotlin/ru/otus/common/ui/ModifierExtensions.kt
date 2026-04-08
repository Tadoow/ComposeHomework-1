package ru.otus.common.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp

@Composable
fun Modifier.discountShape(): Modifier {
    return this then Modifier
        .background(
            brush = Brush.linearGradient(
                listOf(
                    colorResource(R.color.purple_200),
                    colorResource(R.color.purple_500)
                ),
                start = Offset.Infinite.copy(x = 0f),
                end = Offset.Infinite.copy(y = 0f)
            ),
            shape = RoundedCornerShape(
                topEnd = 10.dp,
                topStart = 40.dp,
                bottomEnd = 40.dp,
                bottomStart = 40.dp,
            )
        )
        .border(
            width = 2.dp,
            color = colorResource(R.color.white),
            shape = RoundedCornerShape(
                topEnd = 10.dp,
                topStart = 40.dp,
                bottomEnd = 40.dp,
                bottomStart = 40.dp,
            )
        )
}
