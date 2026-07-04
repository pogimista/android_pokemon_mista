package com.mista.template.project.pokemon.presentation

import androidx.fragment.app.Fragment
import com.mista.template.project.base.BaseKey
import kotlinx.parcelize.Parcelize

@Parcelize
data class PokemonDetailKey(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val baseExperience: Int?,
) : BaseKey() {
    override fun instantiateFragment(): Fragment = PokemonDetailFragment()
}
