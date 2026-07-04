package com.mista.template.project.session

import com.mista.template.project.pokemon.data.model.PokemonListItem

class TransientSession {

    var userId: CacheWrapper<Int> = TransientWrapper()
    var searchHistory: CacheWrapper<List<String>> = TransientWrapper()
    var pokemonList: CacheWrapper<List<PokemonListItem>> = TransientWrapper()
    var pokemonListHasMore: CacheWrapper<Boolean> = TransientWrapper()

    fun clearAll() {
        userId.clear()
        searchHistory.clear()
        pokemonList.clear()
        pokemonListHasMore.clear()
    }
}
