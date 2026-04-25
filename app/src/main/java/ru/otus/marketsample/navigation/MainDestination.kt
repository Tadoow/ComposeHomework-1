package ru.otus.marketsample.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import ru.otus.marketsample.MainScreen
import ru.otus.marketsample.products.navigation.Product
import ru.otus.marketsample.promo.navigation.Promo

enum class NavigationBarItem(
    val route: Any,
    @field:StringRes
    val label: Int,
    @field:DrawableRes
    val icon: Int,
    val contentDescription: String,
) {
    PRODUCTS(
        route = Product,
        label = ru.otus.marketsample.R.string.title_products,
        icon = ru.otus.common.ui.R.drawable.ic_list,
        contentDescription = ""
    ),
    PROMO(
        route = Promo,
        label = ru.otus.marketsample.R.string.title_promo,
        icon = ru.otus.common.ui.R.drawable.ic_discount,
        contentDescription = ""
    )
}

@Serializable
data object Main

internal fun NavGraphBuilder.main(onProductItemClick: (String) -> Unit) {
    composable<Main> { MainScreen(onProductItemClick = onProductItemClick) }
}
