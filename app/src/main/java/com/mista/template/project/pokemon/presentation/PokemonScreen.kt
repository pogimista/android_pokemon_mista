package com.mista.template.project.pokemon.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mista.template.project.R
import com.mista.template.project.ui.components.BaseScreen
import com.mista.template.project.ui.theme.AppColors
import com.mista.template.project.ui.theme.AppFonts
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PokemonScreen(
    modifier: Modifier = Modifier,
    viewModel: PokemonViewModel = koinViewModel(),
) {
    val colors = AppColors.colors
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val searchHistory by viewModel.searchHistory.collectAsStateWithLifecycle()
    var query by rememberSaveable { mutableStateOf("") }

    BaseScreen(modifier = modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text(stringResource(R.string.pokemon_search_hint), style = AppFonts.regular, color = colors.textSecondary) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            textStyle = AppFonts.regular.copy(color = colors.textPrimary),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { viewModel.getPokemon(query) }),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = colors.primary,
                unfocusedBorderColor = colors.border,
                cursorColor          = colors.primary,
            ),
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { viewModel.getPokemon(query) },
            modifier = Modifier.fillMaxWidth(),
            enabled = query.isNotBlank(),
            colors = ButtonDefaults.buttonColors(
                containerColor         = colors.primary,
                contentColor           = colors.white,
                disabledContainerColor = colors.textDisabled,
                disabledContentColor   = colors.colorMuted,
            ),
        ) {
            Text(stringResource(R.string.pokemon_search_button), style = AppFonts.semiBold)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.browse() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.backgroundSecondary,
                contentColor   = colors.textPrimary,
            ),
        ) {
            Text(stringResource(R.string.pokemon_browse_button), style = AppFonts.semiBold)
        }

        if (searchHistory.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.pokemon_recent_searches),
                style = AppFonts.medium.copy(color = colors.textSecondary),
                modifier = Modifier.align(Alignment.Start),
            )
            Spacer(modifier = Modifier.height(4.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                searchHistory.forEach { name ->
                    InputChip(
                        selected = false,
                        onClick = {
                            query = name
                            viewModel.getPokemon(name)
                        },
                        label = { Text(name, style = AppFonts.regular.copy(color = colors.textPrimary)) },
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.pokemon_remove_history, name),
                                tint = colors.colorMuted,
                            )
                        },
                        colors = InputChipDefaults.inputChipColors(
                            containerColor      = colors.backgroundSecondary,
                            labelColor          = colors.textPrimary,
                            trailingIconColor   = colors.colorMuted,
                        ),
                    )
                }
            }
        }

        if (uiState is PokemonUiState.Error) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = (uiState as PokemonUiState.Error).message,
                style = AppFonts.regular.copy(color = colors.danger),
            )
        }
    }
    }
}
