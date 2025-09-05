package com.example.graphqldemo.data

import com.example.CountriesQuery
import com.example.CountryQuery
import com.example.graphqldemo.domain.DetailedCountry
import com.example.graphqldemo.domain.SimpleCountry

fun CountryQuery.Country.toDetailedCountry(): DetailedCountry {
    return DetailedCountry(
        code = code,
        name = name,
        emoji = emoji,
        capital = capital ?: "No capital",
        currency = currency ?: "No currency",
        languages = languages?.mapNotNull { name } ?: "No languages",
        continent = continent?.name ?: "No continent"
    )
}


fun CountriesQuery.Country.toSimpleCountry(): SimpleCountry {
    return SimpleCountry(
        code = code,
        name = name,
        emoji = emoji,
        capital = capital ?: "No capital"
    )
}



