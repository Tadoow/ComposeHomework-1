package ru.otus.marketsample

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import ru.otus.marketsample.navigation.MainNavHost
import ru.otus.marketsample.navigation.NavigationBarItem

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    onProductItemClick: (String) -> Unit,
) {
    val navController = rememberNavController()
    val navigationBarItems = listOf(
        NavigationBarItem.PRODUCTS,
        NavigationBarItem.PROMO,
    )
    var selectedBarItemIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                navigationBarItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        modifier = Modifier.size(24.dp),
                        selected = index == selectedBarItemIndex,
                        onClick = {
                            navController.navigate(item.route)
                            selectedBarItemIndex = index
                        },
                        icon = {
                            Icon(
                                painter = painterResource(item.icon),
                                contentDescription = item.contentDescription
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(item.label)
                            )
                        },
                    )
                }
            }
        }
    ) { contentPadding ->
        MainNavHost(
            modifier = Modifier.padding(contentPadding),
            navController = navController,
            onProductItemClick = onProductItemClick,
        )
    }
}
