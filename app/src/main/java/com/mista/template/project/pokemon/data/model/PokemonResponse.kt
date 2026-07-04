package com.mista.template.project.pokemon.data.model

import com.squareup.moshi.Json

data class PokemonResponse(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    @Json(name = "base_experience") val baseExperience: Int?,
    val sprites: Sprites,
)

data class Sprites(
    @Json(name = "front_default") val frontDefault: String?,
)
