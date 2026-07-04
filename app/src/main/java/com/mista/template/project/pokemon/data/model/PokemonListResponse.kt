package com.mista.template.project.pokemon.data.model

import com.squareup.moshi.Json

data class PokemonListResponse(
    @Json(name = "count") val count: Int,
    @Json(name = "next") val next: String?,
    @Json(name = "results") val results: List<PokemonListItem>,
)
