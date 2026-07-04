package com.mista.template.project.pokemon.presentation

import androidx.fragment.app.Fragment
import com.mista.template.project.base.BaseKey
import kotlinx.parcelize.Parcelize

@Parcelize
data class PokemonSearchKey(private val id: Int = 0) : BaseKey() {
    override fun instantiateFragment(): Fragment = PokemonSearchFragment()
}
