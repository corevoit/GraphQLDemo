package com.example.graphqldemo.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.graphqldemo.domain.DetailedCountry
import com.example.graphqldemo.domain.SimpleCountry


@Composable
fun CountriesScreen(
    state: CountriesViewModel.CountriesState,
    OnSelectCountry: (code: String) -> Unit,
    OnDismissCountryDialog: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        if(state.internet.isNotEmpty()) {
            Text(
                text = state.internet,
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            if(state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.countries) { country ->
                        CountryItem(
                            country = country,
                            modifier = Modifier.fillMaxWidth()
                                .clickable { OnSelectCountry(country.code.toString()) }
                                .padding(16.dp)
                        )
                    }
                }
            }
            state.selectedCountry?.let {
                CountryDialog(
                    country = state.selectedCountry, onDismiss = OnDismissCountryDialog,
                    modifier = Modifier
                        .clip(RoundedCornerShape(5.dp))
                        .background(Color.White)
                        .padding(16.dp)
                )
            }
        }

    }
}

@Composable
private fun CountryItem(
    country: SimpleCountry,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = country.emoji.toString(),
            fontSize = 50.sp
        )
        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)

        ) {
            Text(
                text = country.name.toString(),
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "${country.capital}",
                fontSize = 16.sp
            )
        }
    }
}

@Composable
 fun CountryDialog(
     country : DetailedCountry,
     onDismiss: ()-> Unit,
     modifier: Modifier = Modifier
 ) {
    Dialog(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = modifier
                .width(300.dp)
        ) {
            Text(
                text = "${country.emoji} ",
                fontSize = 150.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Continent: ${country.continent} ${country.code}",
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Country: ${country.name}",
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Capital: ${country.capital}",
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Currency: ${country.currency}",
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Language: ${country.languages}",
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.width(16.dp))

        }
    }
}