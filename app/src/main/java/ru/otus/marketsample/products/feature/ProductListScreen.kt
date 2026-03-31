package ru.otus.marketsample.products.feature

import android.app.Activity
import android.widget.Toast
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.clickable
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
import androidx.core.os.bundleOf
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.findNavController
import ru.otus.marketsample.R
import ru.otus.marketsample.products.feature.ui.ProductListItem

@Composable
fun ProductListScreen(viewModel: ProductListViewModel) {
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
                        items(screenState.productListState, key = { it.id }) { product ->
                            ProductListItem(
                                product = product,
                                modifier = Modifier.clickable(
                                    interactionSource = null,
                                    indication = null
                                ) {
                                    (context as? Activity)?.findNavController(R.id.nav_host_activity_main)
                                        ?.navigate(
                                            resId = R.id.action_main_to_details,
                                            args = bundleOf("productId" to product.id),
                                        )
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
