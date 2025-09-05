package com.example.graphqldemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.graphqldemo.presentation.CountriesScreen
import com.example.graphqldemo.presentation.CountriesViewModel
import com.example.graphqldemo.ui.theme.GraphQLDemoTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GraphQLDemoTheme {
                val viewModel = hiltViewModel<CountriesViewModel>()

                val state by viewModel.state.collectAsState()

                CountriesScreen(
                    state = state,
                    OnSelectCountry = viewModel::selectCountry,
                    OnDismissCountryDialog = {viewModel.dismissCountryDialog() }
                )
            }
        }
    }
}

