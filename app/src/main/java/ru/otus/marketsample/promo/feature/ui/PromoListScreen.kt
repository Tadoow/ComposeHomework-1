package ru.otus.marketsample.promo.feature.ui

import android.widget.Toast
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.otus.marketsample.promo.feature.PromoListViewModel

@Composable
fun PromoListScreen(viewModel: PromoListViewModel) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Crossfade(targetState = uiState) { screenState ->
        when {
            screenState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            }

            screenState.hasError -> {
                Toast.makeText(
                    context,
                    screenState.errorProvider(context),
                    Toast.LENGTH_SHORT
                ).show()

                viewModel.errorHasShown()
            }

            else -> {
                PullToRefreshBox(
                    isRefreshing = screenState.isRefreshing,
                    onRefresh = viewModel::refresh
                ) {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(screenState.promoListState, key = { it.id }) { promo ->
                            PromoListItem(promo = promo)
                        }
                    }
                }
            }
        }
    }
}
