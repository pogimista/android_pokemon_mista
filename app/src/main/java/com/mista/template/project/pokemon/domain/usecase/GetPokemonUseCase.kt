package com.mista.template.project.pokemon.domain.usecase

import com.mista.template.project.base.BaseUseCase
import com.mista.template.project.pokemon.data.model.PokemonResponse
import com.mista.template.project.pokemon.domain.repository.PokemonRepository

class GetPokemonUseCase(
    private val repository: PokemonRepository,
) : BaseUseCase<String, PokemonResponse>() {
    override suspend fun execute(params: String): PokemonResponse = repository.getPokemon(params)
}
