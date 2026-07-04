package com.mista.template.project

import android.os.Bundle
import com.mista.template.project.base.BaseActivity
import com.mista.template.project.base.BaseKey
import com.mista.template.project.pokemon.presentation.PokemonSearchKey

class MainActivity : BaseActivity() {

    override val initialKey: BaseKey = PokemonSearchKey()
    override val containerId: Int = R.id.container

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
