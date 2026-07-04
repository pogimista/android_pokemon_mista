package com.mista.template.project.pokemon.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mista.template.project.R
import com.mista.template.project.pokemon.data.model.PokemonListItem
import com.mista.template.project.ui.components.BaseScreen
import com.mista.template.project.ui.theme.AppColors
import com.mista.template.project.ui.theme.AppFonts
import com.valentinilk.shimmer.ShimmerBounds
import com.valentinilk.shimmer.rememberShimmer
import com.valentinilk.shimmer.shimmer

@Composable
fun PokemonsScreen(
    modifier: Modifier = Modifier,
    viewModel: PokemonsViewModel,
) {
    val colors = AppColors.colors
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val shimmerInstance = rememberShimmer(shimmerBounds = ShimmerBounds.Window)

    val nearBottom by remember {
        derivedStateOf {
            val lastVisible = listState.layoutInfo.visibleItemsInfo.lastOrNull()
            lastVisible != null &&
                lastVisible.index >= listState.layoutInfo.totalItemsCount - 5
        }
    }

    LaunchedEffect(nearBottom) {
        if (nearBottom) viewModel.loadMore()
    }

    BaseScreen(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.background),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.base)
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = { viewModel.navigateBack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.action_back),
                        tint = colors.textPrimary,
                    )
                }
                Text(
                    text = stringResource(R.string.pokemon_list_title),
                    style = AppFonts.semiBold.copy(color = colors.textPrimary),
                )
            }
            HorizontalDivider(color = colors.divider)

            if (uiState.isLoadingInitial) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(15) {
                        ShimmerPokemonItem(shimmerInstance)
                        HorizontalDivider(color = colors.listDivider)
                    }
                }
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(uiState.items, key = { it.id }) { item ->
                        PokemonListItemRow(
                            item = item,
                            onClick = { viewModel.onItemClick(item.name) },
                        )
                        HorizontalDivider(color = colors.listDivider)
                    }

                    if (uiState.isLoadingMore) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    color = colors.primary,
                                    strokeWidth = 2.dp,
                                )
                            }
                        }
                    }

                    if (uiState.error != null && !uiState.isLoadingInitial) {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(
                                    text = uiState.error ?: "",
                                    style = AppFonts.regular.copy(color = colors.danger),
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                TextButton(onClick = { viewModel.loadMore() }) {
                                    Text(
                                        text = stringResource(R.string.action_retry),
                                        style = AppFonts.medium.copy(color = colors.primary),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (uiState.error != null && uiState.isLoadingInitial) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = uiState.error!!,
                        style = AppFonts.regular.copy(color = colors.danger),
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(onClick = { viewModel.loadInitial() }) {
                        Text(
                            text = stringResource(R.string.action_retry),
                            style = AppFonts.medium.copy(color = colors.primary),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PokemonListItemRow(
    item: PokemonListItem,
    onClick: () -> Unit,
) {
    val colors = AppColors.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "#%03d".format(item.id),
            style = AppFonts.medium.copy(color = colors.textSecondary),
            modifier = Modifier.width(52.dp),
        )
        Text(
            text = item.name.replaceFirstChar { it.uppercase() },
            style = AppFonts.medium.copy(color = colors.textPrimary),
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = colors.colorMuted,
            modifier = Modifier.size(20.dp),
        )
    }
}

@Composable
private fun ShimmerPokemonItem(shimmerInstance: com.valentinilk.shimmer.Shimmer) {
    val colors = AppColors.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .width(44.dp)
                .height(12.dp)
                .clip(RoundedCornerShape(4.dp))
                .shimmer(shimmerInstance)
                .background(colors.backgroundTertiary),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .height(12.dp)
                .clip(RoundedCornerShape(4.dp))
                .shimmer(shimmerInstance)
                .background(colors.backgroundTertiary),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(RoundedCornerShape(4.dp))
                .shimmer(shimmerInstance)
                .background(colors.backgroundTertiary),
        )
    }
}
