package com.example.graphqldemo.domain

interface NetworkConnectivityChecker {

    fun isInternetAvailable() : Boolean
}