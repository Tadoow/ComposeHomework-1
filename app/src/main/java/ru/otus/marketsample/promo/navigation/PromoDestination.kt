package ru.otus.marketsample.promo.navigation

import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import ru.otus.marketsample.MarketSampleApp
import ru.otus.marketsample.promo.feature.PromoListViewModel
import ru.otus.marketsample.promo.feature.di.DaggerPromoComponent
import ru.otus.marketsample.promo.feature.ui.PromoListScreen

@Serializable
data object Promo

internal fun NavGraphBuilder.promo() {
    composable<Promo> {
        val context = LocalContext.current
        val factory = remember {
            val appComponent = (context.applicationContext as MarketSampleApp).appComponent
            DaggerPromoComponent.factory()
                .create(dependencies = appComponent)
                .getViewModelFactory()
        }
        val viewModel = viewModel<PromoListViewModel>(factory = factory)
        PromoListScreen(viewModel)
    }
}
