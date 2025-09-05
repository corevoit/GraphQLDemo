package com.example.graphqldemo.di

import android.app.Application
import android.content.Context
import com.apollographql.apollo3.ApolloClient
import com.example.graphqldemo.data.ApolloCountryClient
import com.example.graphqldemo.data.NetworkChecker
import com.example.graphqldemo.domain.CountryClient
import com.example.graphqldemo.domain.GetCountriesUseCase
import com.example.graphqldemo.domain.GetCountryUseCase
import com.example.graphqldemo.domain.NetworkConnectivityChecker
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApolloClient() : ApolloClient {
        return ApolloClient.Builder()
            .serverUrl("https://countries.trevorblades.com/graphql")
            .build()
    }

    @Provides
    @Singleton
    fun provideCountryClient(apolloClient: ApolloClient) : CountryClient {
        return ApolloCountryClient(apolloClient = apolloClient)
    }

    @Provides
    @Singleton
    fun provideGetCountryUseCases(countryClient: CountryClient) : GetCountryUseCase {
        return GetCountryUseCase(countryClient = countryClient)
    }

    @Provides
    @Singleton
    fun provideGetCountriesUseCases(countryClient: CountryClient) : GetCountriesUseCase {
        return GetCountriesUseCase(countryClient = countryClient)
    }



    @Provides
    fun provideNetworkChecker(
        @ApplicationContext context: Context
    ): NetworkConnectivityChecker {
        return NetworkChecker(context)
    }
}