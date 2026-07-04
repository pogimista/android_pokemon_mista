package com.mista.template.project.pokemon.domain.usecase

import com.mista.template.project.base.BaseUseCase
import com.mista.template.project.pokemon.data.model.PokemonListResponse
import com.mista.template.project.pokemon.domain.repository.PokemonRepository

class GetPokemonListUseCase(
    private val repository: PokemonRepository,
) : BaseUseCase<GetPokemonListUseCase.Params, PokemonListResponse>() {

    data class Params(val limit: Int, val offset: Int)

    override suspend fun execute(params: Params): PokemonListResponse =
        repository.getPokemonList(params.limit, params.offset)
}
