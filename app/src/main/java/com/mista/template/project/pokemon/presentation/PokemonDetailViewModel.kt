package com.mista.template.project.pokemon.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.mista.template.project.base.BaseViewModel
import com.mista.template.project.base.BaseViewModelDeps

class PokemonDetailViewModel(
    deps: BaseViewModelDeps,
) : BaseViewModel(deps) {

    private val _id = MutableLiveData(0)
    val id: LiveData<Int> = _id

    private val _name = MutableLiveData("")
    val name: LiveData<String> = _name

    private val _height = MutableLiveData(0)
    val height: LiveData<Int> = _height

    private val _weight = MutableLiveData(0)
    val weight: LiveData<Int> = _weight

    private val _baseExperience = MutableLiveData<Int?>(null)
    val baseExperience: LiveData<Int?> = _baseExperience

    private val _hasBaseExperience = MutableLiveData(false)
    val hasBaseExperience: LiveData<Boolean> = _hasBaseExperience

    fun load() {
        val key = getScreenParcel<PokemonDetailKey>()
        _id.value = key.id
        _name.value = key.name.replaceFirstChar { it.uppercase() }
        _height.value = key.height
        _weight.value = key.weight
        _baseExperience.value = key.baseExperience
        _hasBaseExperience.value = key.baseExperience != null
    }
}
