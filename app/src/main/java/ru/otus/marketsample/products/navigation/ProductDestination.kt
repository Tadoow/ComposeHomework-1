package ru.otus.marketsample.products.navigation

import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import ru.otus.marketsample.MarketSampleApp
import ru.otus.marketsample.products.feature.ProductListViewModel
import ru.otus.marketsample.products.feature.di.DaggerProductListComponent
import ru.otus.marketsample.products.feature.ui.ProductListScreen

@Serializable
data object Product

internal fun NavGraphBuilder.product(onProductItemClick: (String) -> Unit) {
    composable<Product> {
        val context = LocalContext.current
        val factory = remember {
            val appComponent = (context.applicationContext as MarketSampleApp).appComponent
            DaggerProductListComponent.factory()
                .create(appComponent)
                .getViewModelFactory()
        }
        val viewModel = viewModel<ProductListViewModel>(factory = factory)
        ProductListScreen(
            viewModel = viewModel,
            onProductItemClick = onProductItemClick,
        )
    }
}
