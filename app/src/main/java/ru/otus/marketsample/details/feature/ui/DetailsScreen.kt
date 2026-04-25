package ru.otus.marketsample.details.feature.ui

import android.widget.Toast
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import ru.otus.marketsample.details.feature.DetailsViewModel

@Composable
fun DetailsScreen(viewModel: DetailsViewModel) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Crossfade(
        modifier = Modifier.systemBarsPadding(),
        targetState = uiState
    ) { screenState ->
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
                Column(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        model = uiState.detailsState.image,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp),
                        contentScale = ContentScale.Crop
                    )
                    Text(
                        text = uiState.detailsState.name,
                        fontSize = 24.sp,
                        color = colorResource(ru.otus.common.ui.R.color.black)
                    )
                    if (uiState.detailsState.hasDiscount) {
                        Text(
                            modifier = Modifier
                                .padding(horizontal = 10.dp)
                                .align(Alignment.End),
                            text = uiState.detailsState.discount,
                            fontSize = 20.sp,
                            color = colorResource(ru.otus.common.ui.R.color.black)
                        )
                    }
                    Text(
                        modifier = Modifier
                            .padding(14.dp)
                            .align(Alignment.End),
                        text = "${uiState.detailsState.price} руб",
                        fontSize = 18.sp,
                        color = colorResource(ru.otus.common.ui.R.color.purple_500),
                    )
                    Button(
                        modifier = Modifier
                            .padding(10.dp)
                            .align(Alignment.End),
                        onClick = {}
                    ) {
                        Text(
                            modifier = Modifier.padding(14.dp),
                            text = "Add to cart".uppercase(),
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}
