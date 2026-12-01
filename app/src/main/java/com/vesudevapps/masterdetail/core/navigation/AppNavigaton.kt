package com.vesudevapps.masterdetail.core.navigation


import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.vesudevapps.masterdetail.presentation.detail.DogDetailsScreen
import com.vesudevapps.masterdetail.presentation.list.DogsScreen


@Composable
fun AppNavigation() {

    val backStack = rememberNavBackStack(DogScreen)

    NavDisplay(backStack = backStack, entryProvider = entryProvider {

        entry<DogScreen> {
            DogsScreen(

                onDogClicked = { id ->

                    backStack.add(DogDetails(id))

                }
            )
        }

        entry<DogDetails> { id ->

            DogDetailsScreen(id = id.id, onBackSelected = { backStack.removeLastOrNull() })

        }


    })
}