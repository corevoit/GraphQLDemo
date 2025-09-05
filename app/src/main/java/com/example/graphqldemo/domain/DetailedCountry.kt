package com.example.graphqldemo.domain

data class DetailedCountry(
    val code: String?,
    val name: String?,
    val emoji: String?,
    val capital: String,
    val currency: String,
    val languages: Any,
    val continent: String?
)
