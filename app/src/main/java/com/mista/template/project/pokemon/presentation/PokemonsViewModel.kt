package com.mista.template.project.pokemon.presentation

import androidx.lifecycle.viewModelScope
import com.mista.template.project.base.BaseViewModel
import com.mista.template.project.base.BaseViewModelDeps
import com.mista.template.project.base.error.AppError
import com.mista.template.project.pokemon.data.model.PokemonListItem
import com.mista.template.project.pokemon.domain.usecase.GetPokemonListUseCase
import com.mista.template.project.pokemon.domain.usecase.GetPokemonUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PokemonsUiState(
    val items: List<PokemonListItem> = emptyList(),
    val isLoadingInitial: Boolean = false,
    val isLoadingMore: Boolean = false,
    val hasMore: Boolean = true,
    val error: String? = null,
)

class PokemonsViewModel(
    deps: BaseViewModelDeps,
    private val getPokemonListUseCase: GetPokemonListUseCase,
    private val getPokemonUseCase: GetPokemonUseCase,
) : BaseViewModel(deps) {

    private val _uiState = MutableStateFlow(PokemonsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        val cached = transientSession.pokemonList.value
        if (cached != null) {
            _uiState.value = PokemonsUiState(
                items = cached,
                hasMore = transientSession.pokemonListHasMore.value ?: true,
            )
        } else {
            loadInitial()
        }
    }

    fun loadInitial() {
        viewModelScope.launch {
            _uiState.value = PokemonsUiState(isLoadingInitial = true)
            getPokemonListUseCase(GetPokemonListUseCase.Params(PAGE_SIZE, 0))
                .onSuccess { response ->
                    transientSession.pokemonList.value = response.results
                    transientSession.pokemonListHasMore.value = response.next != null
                    _uiState.value = PokemonsUiState(
                        items = response.results,
                        hasMore = response.next != null,
                    )
                }
                .onFailure { error ->
                    val appError = error as? AppError ?: AppError.Unexpected(error)
                    _uiState.value = PokemonsUiState(error = getErrorMessage(appError))
                }
        }
    }

    fun loadMore() {
        val state = _uiState.value
        if (state.isLoadingMore || !state.hasMore || state.isLoadingInitial) return
        viewModelScope.launch {
            _uiState.value = state.copy(isLoadingMore = true, error = null)
            getPokemonListUseCase(GetPokemonListUseCase.Params(PAGE_SIZE, state.items.size))
                .onSuccess { response ->
                    val updated = state.items + response.results
                    transientSession.pokemonList.value = updated
                    transientSession.pokemonListHasMore.value = response.next != null
                    _uiState.value = _uiState.value.copy(
                        items = updated,
                        isLoadingMore = false,
                        hasMore = response.next != null,
                    )
                }
                .onFailure { error ->
                    val appError = error as? AppError ?: AppError.Unexpected(error)
                    _uiState.value = _uiState.value.copy(
                        isLoadingMore = false,
                        error = getErrorMessage(appError),
                    )
                }
        }
    }

    fun onItemClick(name: String) {
        viewModelScope.launch {
            showLoading()
            getPokemonUseCase(name)
                .onSuccess { pokemon ->
                    navigateTo(
                        PokemonDetailKey(
                            id = pokemon.id,
                            name = pokemon.name,
                            height = pokemon.height,
                            weight = pokemon.weight,
                            baseExperience = pokemon.baseExperience,
                        )
                    )
                }
                .onFailure { error ->
                    val appError = error as? AppError ?: AppError.Unexpected(error)
                    _uiState.value = _uiState.value.copy(error = getErrorMessage(appError))
                }
            hideLoading()
        }
    }

    companion object {
        private const val PAGE_SIZE = 20
    }
}
