package ru.otus.marketsample.products.feature.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import ru.otus.marketsample.products.feature.ProductState

@Composable
fun ProductListItem(
    product: ProductState,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Max)
            .padding(horizontal = 16.dp, vertical = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProductListItemAsyncImage(
            modifier = Modifier.weight(1f),
            image = product.image,
            hasDiscount = product.hasDiscount,
            discount = product.discount
        )
        VerticalDivider(modifier = Modifier.padding(vertical = 8.dp))
        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = product.name,
                fontSize = 18.sp,
                color = colorResource(ru.otus.common.ui.R.color.black),
                overflow = TextOverflow.Ellipsis,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Medium,
                maxLines = 2,
            )
            Text(
                modifier = Modifier
                    .padding(top = 12.dp)
                    .background(color = Color(0xFFFFF3E0), RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .align(Alignment.End),
                color = colorResource(ru.otus.common.ui.R.color.purple_500),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                text = product.price
            )
        }
    }
}

@Composable
private fun ProductListItemAsyncImage(
    image: String,
    hasDiscount: Boolean,
    discount: String,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        AsyncImage(
            model = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop,
        )
        if (hasDiscount) {
            Text(
                modifier = Modifier
                    .padding(8.dp)
                    .background(
                        brush = Brush.linearGradient(
                            listOf(
                                colorResource(ru.otus.common.ui.R.color.purple_200),
                                colorResource(ru.otus.common.ui.R.color.purple_500)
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
                        color = colorResource(ru.otus.common.ui.R.color.white),
                        shape = RoundedCornerShape(
                            topEnd = 10.dp,
                            topStart = 40.dp,
                            bottomEnd = 40.dp,
                            bottomStart = 40.dp,
                        )
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
                    .align(Alignment.TopEnd),
                text = discount,
                color = colorResource(ru.otus.common.ui.R.color.white),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@PreviewFontScale
@Composable
private fun ProductListItemPreview() {
    val product = ProductState(
        id = "productListItemId",
        name = "Product Name",
        image = "https://example.com/image.jpg",
        price = "2000 руб",
        hasDiscount = true,
        discount = "-20%"
    )
    ProductListItem(product)
}
