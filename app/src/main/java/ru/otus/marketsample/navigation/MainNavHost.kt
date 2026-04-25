package ru.otus.marketsample.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import ru.otus.marketsample.products.navigation.Product
import ru.otus.marketsample.products.navigation.product
import ru.otus.marketsample.promo.navigation.promo

@Composable
fun MainNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    onProductItemClick: (String) -> Unit,
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Product
    ) {
        product(onProductItemClick = onProductItemClick)
        promo()
    }
}
