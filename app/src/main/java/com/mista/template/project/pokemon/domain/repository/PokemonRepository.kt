package com.mista.template.project.pokemon.domain.repository

import com.mista.template.project.pokemon.data.model.PokemonListResponse
import com.mista.template.project.pokemon.data.model.PokemonResponse

interface PokemonRepository {
    suspend fun getPokemon(name: String): PokemonResponse
    suspend fun getPokemonList(limit: Int, offset: Int): PokemonListResponse
}
