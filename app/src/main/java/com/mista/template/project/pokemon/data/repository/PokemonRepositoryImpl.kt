package com.mista.template.project.pokemon.data.repository

import com.mista.template.project.pokemon.data.api.PokemonApi
import com.mista.template.project.pokemon.data.model.PokemonListResponse
import com.mista.template.project.pokemon.data.model.PokemonResponse
import com.mista.template.project.pokemon.domain.repository.PokemonRepository

class PokemonRepositoryImpl(private val api: PokemonApi) : PokemonRepository {
    override suspend fun getPokemon(name: String): PokemonResponse = api.getPokemon(name)
    override suspend fun getPokemonList(limit: Int, offset: Int): PokemonListResponse =
        api.getPokemonList(limit, offset)
}
