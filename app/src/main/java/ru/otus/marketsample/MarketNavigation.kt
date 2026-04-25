package ru.otus.marketsample

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import ru.otus.marketsample.details.navigation.Details
import ru.otus.marketsample.details.navigation.details
import ru.otus.marketsample.navigation.Main
import ru.otus.marketsample.navigation.main

@Composable
fun MarketNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Main
    ) {
        main(
            onProductItemClick = { productId ->
                navController.navigate(Details(productId = productId))
            }
        )
        details()
    }
}
