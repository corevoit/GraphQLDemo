package com.example.graphqldemo.presentation

import android.Manifest.*
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.graphqldemo.domain.DetailedCountry
import com.example.graphqldemo.domain.GetCountriesUseCase
import com.example.graphqldemo.domain.GetCountryUseCase
import com.example.graphqldemo.domain.NetworkConnectivityChecker
import com.example.graphqldemo.domain.SimpleCountry
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CountriesViewModel @Inject constructor(
    private val getCountriesUseCase: GetCountriesUseCase,
    private val getCountryUseCase: GetCountryUseCase,
    private val networkChecker: NetworkConnectivityChecker
) : ViewModel() {

    private val _state = MutableStateFlow(CountriesState())
    val state = _state.asStateFlow()

    init {
        performNetworkOperation()
    }

    @RequiresPermission(permission.ACCESS_NETWORK_STATE)
    private fun performNetworkOperation() {
        if(networkChecker.isInternetAvailable()) {
            viewModelScope.launch {
                _state.update {
                    it.copy(
                        isLoading = true
                    )
                }
                _state.update {
                    it.copy(
                        countries = getCountriesUseCase.execute(),
                        isLoading = false
                    )
                }
            }
        } else{
            _state.update {
                it.copy(
                    isLoading = false,
                    internet = "No Internet Connection"
                )
            }
        }
    }

    fun selectCountry(code: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    selectedCountry = getCountryUseCase.execute(code)
                )
            }
        }
    }

    fun dismissCountryDialog() {
        _state.update {
            it.copy(
                selectedCountry = null
            )
        }
    }

    data class CountriesState(
        val countries: List<SimpleCountry> = emptyList(),
        val isLoading: Boolean = false,
        val selectedCountry: DetailedCountry? = null,
        val internet : String = ""
    )
}