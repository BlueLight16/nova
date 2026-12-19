package com.example.nova.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nova.R
import com.example.nova.data.AndroidProfileOption
import com.example.nova.data.MediaQualityOption
import com.example.nova.data.NovaContentRepository
import com.example.nova.data.RoadmapCategory
import com.example.nova.ui.NovaUiState
import com.example.nova.ui.components.NovaBulletLine
import com.example.nova.ui.components.NovaCard
import com.example.nova.ui.components.NovaMiniCard
import com.example.nova.ui.components.NovaScrollTopFab
import com.example.nova.ui.components.NovaSectionHeader
import com.example.nova.ui.theme.NovaBgDark
import com.example.nova.ui.theme.NovaBgSoft
import com.example.nova.ui.theme.NovaBlue
import com.example.nova.ui.theme.NovaBlueDark
import com.example.nova.ui.theme.NovaBorderGreen
import com.example.nova.ui.theme.NovaBorderSubtle
import com.example.nova.ui.theme.NovaGreen
import com.example.nova.ui.theme.NovaGreenDark
import com.example.nova.ui.theme.NovaGreenSoftBg
import com.example.nova.ui.theme.NovaTextMain
import com.example.nova.ui.theme.NovaTextMuted
import kotlinx.coroutines.launch

@Composable
fun FeaturesScreen(
    uiState: NovaUiState,
    onAndroidProfileChanged: (AndroidProfileOption) -> Unit,
    onMediaQualityChanged: (MediaQualityOption) -> Unit,
    onRoadmapFilterChanged: (RoadmapCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val showScrollTop by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 400 }
    }
    val animatedStorageRatio by animateFloatAsState(
        targetValue = uiState.storageRatio,
        animationSpec = spring(),
        label = "storageRatio"
    )

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            // Core Features
            item(key = "features") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.features_title),
                        icon = Icons.Rounded.RocketLaunch
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    val rows = NovaContentRepository.features.chunked(2)
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        rows.forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                rowItems.forEach { item ->
                                    NovaMiniCard(modifier = Modifier.weight(1f)) {
                                        Icon(
                                            imageVector = featureIconFor(item.id),
                                            contentDescription = null,
                                            tint = NovaBlue,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = NovaBlue
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = item.description,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = NovaTextMain
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Lightweight & Smoothness Profile Calculator
            item(key = "calculator") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.calc_title),
                        icon = Icons.Rounded.Tune,
                        iconTint = NovaGreen
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.calc_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NovaTextMuted
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = stringResource(R.string.calc_android_label),
                        style = MaterialTheme.typography.labelLarge,
                        color = NovaBlue
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AndroidProfileOption.entries.forEach { option ->
                            val selected = uiState.androidProfile == option
                            FilterChip(
                                selected = selected,
                                onClick = { onAndroidProfileChanged(option) },
                                label = {
                                    Text(
                                        text = option.shortLabel,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = NovaBgSoft,
                                    labelColor = NovaTextMain,
                                    selectedContainerColor = NovaBlue,
                                    selectedLabelColor = NovaBlueDark
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = NovaBorderSubtle,
                                    selectedBorderColor = NovaBlue
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("android_chip_${option.id}")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = stringResource(R.string.calc_media_label),
                        style = MaterialTheme.typography.labelLarge,
                        color = NovaBlue
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MediaQualityOption.entries.forEach { option ->
                            val selected = uiState.mediaQuality == option
                            FilterChip(
                                selected = selected,
                                onClick = { onMediaQualityChanged(option) },
                                label = {
                                    Text(
                                        text = option.shortLabel,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = NovaBgSoft,
                                    labelColor = NovaTextMain,
                                    selectedContainerColor = NovaGreen,
                                    selectedLabelColor = NovaGreenDark
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = NovaBorderSubtle,
                                    selectedBorderColor = NovaGreen
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("media_chip_${option.id}")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = NovaBgDark,
                        border = BorderStroke(1.dp, NovaBorderGreen),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Speed,
                                        contentDescription = null,
                                        tint = NovaGreen,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = stringResource(R.string.calc_storage_header),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = NovaTextMain
                                    )
                                }
                                Text(
                                    text = "≤ ${uiState.mediaQuality.maxEstimateMb} MB / 1024 MB",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = NovaGreen
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            LinearProgressIndicator(
                                progress = { animatedStorageRatio },
                                color = NovaGreen,
                                trackColor = NovaBgSoft,
                                strokeCap = StrokeCap.Round,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(999.dp))
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            AnimatedContent(
                                targetState = uiState.performanceSummary,
                                label = "perfSummary"
                            ) { summary ->
                                Text(
                                    text = summary,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NovaGreen
                                )
                            }
                        }
                    }
                }
            }

            // Roadmap with Filter Chips
            item(key = "roadmap") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.roadmap_title),
                        icon = Icons.Rounded.Map
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = stringResource(R.string.roadmap_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NovaTextMuted
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RoadmapCategory.entries.forEach { category ->
                            val selected = uiState.roadmapFilter == category
                            FilterChip(
                                selected = selected,
                                onClick = { onRoadmapFilterChanged(category) },
                                label = {
                                    Text(
                                        text = category.label,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = NovaBgSoft,
                                    labelColor = NovaTextMain,
                                    selectedContainerColor = NovaGreenSoftBg,
                                    selectedLabelColor = NovaGreen
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = NovaBorderSubtle,
                                    selectedBorderColor = NovaBorderGreen
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("roadmap_filter_${category.name.lowercase()}")
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        uiState.filteredRoadmap.forEach { group ->
                            NovaMiniCard {
                                Text(
                                    text = group.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = NovaBlue
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                group.items.forEach { line ->
                                    NovaBulletLine(text = line)
                                }
                            }
                        }
                    }
                }
            }
        }

        NovaScrollTopFab(
            visible = showScrollTop,
            onClick = { scope.launch { listState.animateScrollToItem(0) } },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 16.dp)
        )
    }
}

private fun featureIconFor(id: String): ImageVector = when (id) {
    "chat" -> Icons.Rounded.ChatBubbleOutline
    "groups" -> Icons.Rounded.Groups
    "themes" -> Icons.Rounded.Palette
    else -> Icons.Rounded.Key
}
