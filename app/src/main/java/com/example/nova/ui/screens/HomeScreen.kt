package com.example.nova.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.DesktopWindows
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Newspaper
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.PhoneIphone
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.VideoCall
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.nova.R
import com.example.nova.data.NovaConstants
import com.example.nova.data.NovaContentRepository
import com.example.nova.data.PlatformInfo
import com.example.nova.ui.NovaUiState
import com.example.nova.ui.components.NovaCard
import com.example.nova.ui.components.NovaIntents
import com.example.nova.ui.components.NovaMiniCard
import com.example.nova.ui.components.NovaPillBadge
import com.example.nova.ui.components.NovaScrollTopFab
import com.example.nova.ui.components.NovaSectionHeader
import com.example.nova.ui.components.NovaSoonTag
import com.example.nova.ui.theme.NovaBgCard
import com.example.nova.ui.theme.NovaBgSoft
import com.example.nova.ui.theme.NovaBlue
import com.example.nova.ui.theme.NovaBlueDark
import com.example.nova.ui.theme.NovaBorderHero
import com.example.nova.ui.theme.NovaBorderSubtle
import com.example.nova.ui.theme.NovaGreen
import com.example.nova.ui.theme.NovaGreenDark
import com.example.nova.ui.theme.NovaGreenSoftBg
import com.example.nova.ui.theme.NovaHeroEnd
import com.example.nova.ui.theme.NovaTextMain
import com.example.nova.ui.theme.NovaTextMuted
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    uiState: NovaUiState,
    onNavigateToContact: () -> Unit,
    onNavigateToFeatures: () -> Unit,
    onNavigateToPrivacy: () -> Unit,
    onPlatformSelected: (String) -> Unit,
    onShareStatusUpdated: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val showScrollTop by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 400 }
    }
    val shareChooserTitle = stringResource(R.string.share_chooser_title)

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            // Hero Showcase Card
            item(key = "hero") {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color.Transparent,
                    border = BorderStroke(1.dp, NovaBorderHero),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(NovaBgCard, NovaHeroEnd)
                                )
                            )
                            .drawBehind {
                                drawCircle(
                                    brush = Brush.radialGradient(
                                        colors = listOf(
                                            NovaBlue.copy(alpha = 0.14f),
                                            Color.Transparent
                                        ),
                                        center = Offset(size.width * 0.5f, size.height * 0.18f),
                                        radius = size.width * 0.65f
                                    )
                                )
                            }
                            .padding(horizontal = 20.dp, vertical = 28.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.nova_brand_icon),
                            contentDescription = stringResource(R.string.cd_nova_logo),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(82.dp)
                                .clip(RoundedCornerShape(22.dp))
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        NovaPillBadge(
                            text = stringResource(R.string.hero_badge),
                            icon = Icons.Rounded.AutoAwesome
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = stringResource(R.string.hero_title),
                            style = MaterialTheme.typography.headlineLarge,
                            color = NovaBlue,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = stringResource(R.string.hero_desc),
                            style = MaterialTheme.typography.bodyLarge,
                            color = NovaTextMain,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = stringResource(R.string.hero_highlight),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = NovaGreen,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = onNavigateToContact,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NovaGreen,
                                contentColor = NovaGreenDark
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 50.dp)
                                .testTag("hero_message_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Send,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.hero_cta_message),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = {
                                    scope.launch {
                                        listState.animateScrollToItem(index = 3)
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = NovaBlue,
                                    contentColor = NovaBlueDark
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("hero_platforms_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Download,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = stringResource(R.string.hero_cta_platforms),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                            OutlinedButton(
                                onClick = {
                                    NovaIntents.shareSite(context, shareChooserTitle)
                                    onShareStatusUpdated(
                                        context.getString(R.string.share_status_copied, NovaConstants.SITE_URL)
                                    )
                                },
                                border = BorderStroke(1.dp, NovaBorderSubtle),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = NovaBgSoft,
                                    contentColor = NovaTextMain
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("hero_share_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Share,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = stringResource(R.string.hero_cta_share),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                        }

                        AnimatedVisibility(visible = uiState.shareStatus != null) {
                            Text(
                                text = uiState.shareStatus.orEmpty(),
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = NovaGreen,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(top = 12.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = stringResource(R.string.hero_micro_note),
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaTextMuted,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Why Nova? Focus Cards
            item(key = "why_nova") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.why_nova_title),
                        icon = Icons.Rounded.Diamond
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    NovaMiniCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VideoCall,
                                contentDescription = null,
                                tint = NovaBlue,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = stringResource(R.string.why_nova_calls_title),
                                style = MaterialTheme.typography.titleMedium,
                                color = NovaBlue
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.why_nova_calls_desc),
                            style = MaterialTheme.typography.bodyMedium,
                            color = NovaTextMain
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    NovaMiniCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = NovaGreen,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = stringResource(R.string.why_nova_light_title),
                                style = MaterialTheme.typography.titleMedium,
                                color = NovaBlue
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.why_nova_light_desc),
                            style = MaterialTheme.typography.bodyMedium,
                            color = NovaTextMain
                        )
                    }
                }
            }

            // Release Notes & News
            item(key = "news") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.news_section_title),
                        icon = Icons.Rounded.Newspaper
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        NovaContentRepository.newsItems.forEach { news ->
                            NovaMiniCard {
                                NovaPillBadge(
                                    text = news.dateBadge,
                                    backgroundColor = NovaGreenSoftBg,
                                    borderColor = NovaGreen.copy(alpha = 0.35f),
                                    contentColor = NovaGreen
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = news.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = NovaBlue
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = news.body,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = NovaTextMain
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        NovaPillBadge(text = stringResource(R.string.version_badge))
                        Text(
                            text = stringResource(R.string.version_summary),
                            style = MaterialTheme.typography.bodySmall,
                            color = NovaTextMuted,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Download & Platform Status
            item(key = "platforms") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    NovaSectionHeader(
                        title = stringResource(R.string.platforms_title),
                        icon = Icons.Rounded.Download
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.platforms_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = NovaTextMuted
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        NovaContentRepository.platforms.forEach { platform ->
                            PlatformStatusCard(
                                platform = platform,
                                icon = platformIconFor(platform.id),
                                onClick = { onPlatformSelected(platform.name) }
                            )
                        }
                    }
                    AnimatedVisibility(visible = uiState.selectedPlatformStatus != null) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = NovaGreenSoftBg,
                            border = BorderStroke(1.dp, NovaGreen.copy(alpha = 0.4f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp)
                        ) {
                            Text(
                                text = uiState.selectedPlatformStatus.orEmpty(),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = NovaGreen,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }

            // Footer / Quick Links Card
            item(key = "footer") {
                NovaCard(modifier = Modifier.widthIn(max = 720.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onNavigateToFeatures,
                            border = BorderStroke(1.dp, NovaBorderSubtle),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = NovaBlue),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("footer_features_button")
                        ) {
                            Text(
                                text = stringResource(R.string.nav_features),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        OutlinedButton(
                            onClick = onNavigateToPrivacy,
                            border = BorderStroke(1.dp, NovaBorderSubtle),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = NovaBlue),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("footer_privacy_button")
                        ) {
                            Text(
                                text = stringResource(R.string.nav_privacy),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    HorizontalDivider(color = NovaBorderSubtle)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.footer_copyright),
                        style = MaterialTheme.typography.bodySmall,
                        color = NovaTextMuted
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.footer_locale),
                        style = MaterialTheme.typography.labelMedium,
                        color = NovaBlue
                    )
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

@Composable
private fun PlatformStatusCard(
    platform: PlatformInfo,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = NovaBgSoft,
        border = BorderStroke(1.dp, NovaBorderHero.copy(alpha = 0.3f)),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("platform_card_${platform.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = NovaBlue,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = platform.displayTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = NovaTextMain
                    )
                }
                NovaSoonTag(text = platform.tag)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = platform.description,
                style = MaterialTheme.typography.bodyMedium,
                color = NovaTextMuted
            )
        }
    }
}

private fun platformIconFor(id: String): ImageVector = when (id) {
    "android" -> Icons.Rounded.PhoneAndroid
    "ios" -> Icons.Rounded.PhoneIphone
    else -> Icons.Rounded.DesktopWindows
}
