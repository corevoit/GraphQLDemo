package com.example.graphqldemo.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.graphqldemo.domain.DetailedCountry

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