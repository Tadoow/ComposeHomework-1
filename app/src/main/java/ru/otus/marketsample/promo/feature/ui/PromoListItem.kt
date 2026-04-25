package ru.otus.marketsample.promo.feature.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import ru.otus.marketsample.promo.feature.PromoState

@Composable
fun PromoListItem(
    promo: PromoState,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(10.dp)
            .background(
                brush = Brush.verticalGradient(
                    listOf(
                        Color.Transparent,
                        colorResource(ru.otus.common.ui.R.color.black),
                    ),
                    startY = with(LocalDensity.current) { 150.dp.toPx() }
                ),
            )
    ) {
        AsyncImage(
            model = promo.image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentScale = ContentScale.Crop,
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .padding(10.dp)
        ) {
            Text(
                text = promo.name,
                fontSize = 24.sp,
                color = colorResource(ru.otus.common.ui.R.color.white),
            )
            Text(
                text = promo.description,
                fontSize = 14.sp,
                color = colorResource(ru.otus.common.ui.R.color.white),
            )
        }
    }
}

@Preview(showBackground = true)
@PreviewFontScale
@Composable
private fun PromoListItemPreview() {
    val promo = PromoState(
        id = "promoListItemId",
        name = "Name",
        description = "Bla bla bla bla",
        image = "https://example.com/image.jpg",
    )
    PromoListItem(promo = promo)
}
