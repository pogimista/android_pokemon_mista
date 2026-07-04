package com.mista.template.project.pokemon.di

import com.mista.template.project.pokemon.data.api.PokemonApi
import com.mista.template.project.pokemon.data.repository.PokemonRepositoryImpl
import com.mista.template.project.pokemon.domain.repository.PokemonRepository
import com.mista.template.project.pokemon.domain.usecase.GetPokemonListUseCase
import com.mista.template.project.pokemon.domain.usecase.GetPokemonUseCase
import com.mista.template.project.pokemon.presentation.PokemonsViewModel
import com.mista.template.project.pokemon.presentation.PokemonDetailViewModel
import com.mista.template.project.pokemon.presentation.PokemonViewModel
import com.squareup.moshi.Moshi
import okhttp3.OkHttpClient
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

val pokemonModule = module {
    single {
        Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .client(get<OkHttpClient>())
            .addConverterFactory(MoshiConverterFactory.create(get<Moshi>()))
            .build()
            .create(PokemonApi::class.java)
    }

    single<PokemonRepository> { PokemonRepositoryImpl(get()) }
    factory { GetPokemonUseCase(get()) }
    factory { GetPokemonListUseCase(get()) }
    viewModelOf(::PokemonViewModel)
    viewModelOf(::PokemonDetailViewModel)
    viewModelOf(::PokemonsViewModel)
}
