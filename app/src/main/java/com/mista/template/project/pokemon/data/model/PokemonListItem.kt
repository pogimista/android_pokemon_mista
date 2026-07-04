package com.mista.template.project.pokemon.data.model

import com.squareup.moshi.Json

data class PokemonListItem(
    @Json(name = "name") val name: String,
    @Json(name = "url") val url: String,
) {
    val id: Int get() = url.trimEnd('/').substringAfterLast('/').toIntOrNull() ?: 0
}
