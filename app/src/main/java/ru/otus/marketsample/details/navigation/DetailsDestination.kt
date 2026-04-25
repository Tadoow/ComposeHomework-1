package ru.otus.marketsample.details.navigation

import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import ru.otus.marketsample.MarketSampleApp
import ru.otus.marketsample.details.feature.DetailsViewModel
import ru.otus.marketsample.details.feature.di.DaggerDetailsComponent
import ru.otus.marketsample.details.feature.ui.DetailsScreen

@Serializable
data class Details(
    val productId: String,
)

internal fun NavGraphBuilder.details() {
    composable<Details> { backStackEntry ->
        val details: Details = backStackEntry.toRoute()
        val context = LocalContext.current
        val factory = remember(details.productId) {
            val appComponent = (context.applicationContext as MarketSampleApp).appComponent
            DaggerDetailsComponent.factory()
                .create(
                    dependencies = appComponent,
                    productId = details.productId,
                )
                .getViewModelFactory()
        }
        val viewModel = viewModel<DetailsViewModel>(factory = factory)
        DetailsScreen(viewModel)
    }
}
