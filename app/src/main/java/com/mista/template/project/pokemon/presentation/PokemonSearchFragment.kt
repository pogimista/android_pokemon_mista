package com.mista.template.project.pokemon.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import com.mista.template.project.base.BaseFragment
import com.mista.template.project.ui.theme.AppTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class PokemonSearchFragment : BaseFragment<PokemonViewModel>() {

    override val viewModel: PokemonViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View = ComposeView(requireContext()).apply {
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
        setContent {
            AppTheme {
                PokemonScreen(viewModel = viewModel)
            }
        }
    }
}
