package com.mista.template.project.pokemon.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import com.mista.template.project.R
import com.mista.template.project.base.BaseFragment
import com.mista.template.project.databinding.FragmentPokemonDetailBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class PokemonDetailFragment : BaseFragment<PokemonDetailViewModel>() {

    override val viewModel: PokemonDetailViewModel by viewModel()

    private lateinit var binding: FragmentPokemonDetailBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_pokemon_detail, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.viewModel = viewModel
        binding.lifecycleOwner = viewLifecycleOwner
        viewModel.load()
    }
}
