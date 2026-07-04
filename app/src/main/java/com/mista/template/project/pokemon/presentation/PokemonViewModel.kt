package com.mista.template.project.pokemon.presentation

import androidx.lifecycle.viewModelScope
import com.mista.template.project.R
import com.mista.template.project.base.BaseViewModel
import com.mista.template.project.base.BaseViewModelDeps
import com.mista.template.project.base.error.AppError
import com.mista.template.project.pokemon.data.model.PokemonResponse
import com.mista.template.project.pokemon.domain.usecase.GetPokemonUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class PokemonUiState {
    object Idle : PokemonUiState()
    data class Success(val pokemon: PokemonResponse) : PokemonUiState()
    data class Error(val message: String) : PokemonUiState()
}

private const val MAX_HISTORY = 10

class PokemonViewModel(
    deps: BaseViewModelDeps,
    private val getPokemonUseCase: GetPokemonUseCase,
) : BaseViewModel(deps) {

    private val _uiState = MutableStateFlow<PokemonUiState>(PokemonUiState.Idle)
    val uiState = _uiState.asStateFlow()

    private val _searchHistory = MutableStateFlow(cacheSession.searchHistory.value.orEmpty())
    val searchHistory = _searchHistory.asStateFlow()

    fun getPokemon(name: String) {
        val query = name.trim().lowercase()
        viewModelScope.launch {
            showLoading(messageRes = R.string.pokemon_searching, cancellable = false)
            getPokemonUseCase(query)
                .onSuccess { pokemon ->
                    saveToHistory(query)
                    navigateTo(PokemonDetailKey(
                        id             = pokemon.id,
                        name           = pokemon.name,
                        height         = pokemon.height,
                        weight         = pokemon.weight,
                        baseExperience = pokemon.baseExperience,
                    ))
                }
                .onFailure { error ->
                    val appError = error as? AppError ?: AppError.Unexpected(error)
                    _uiState.value = PokemonUiState.Error(getErrorMessage(appError))
                }
            hideLoading()
        }
    }

    fun browse() {
        navigateTo(PokemonsKey())
    }

    fun removeFromHistory(name: String) {
        val updated = _searchHistory.value - name
        cacheSession.searchHistory.value = updated
        _searchHistory.value = updated
    }

    private fun saveToHistory(name: String) {
        val updated = (listOf(name) + (_searchHistory.value - name)).take(MAX_HISTORY)
        cacheSession.searchHistory.value = updated
        _searchHistory.value = updated
    }
}
