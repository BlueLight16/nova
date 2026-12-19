package com.example.nova.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.nova.R
import com.example.nova.data.NovaConstants
import com.example.nova.ui.components.NovaPillBadge
import com.example.nova.ui.screens.ContactScreen
import com.example.nova.ui.screens.FeaturesScreen
import com.example.nova.ui.screens.HomeScreen
import com.example.nova.ui.screens.PrivacyScreen
import com.example.nova.ui.theme.NovaBgCard
import com.example.nova.ui.theme.NovaBgDark
import com.example.nova.ui.theme.NovaBlue
import com.example.nova.ui.theme.NovaBlueDark
import com.example.nova.ui.theme.NovaHeroEnd
import com.example.nova.ui.theme.NovaTextMain
import com.example.nova.ui.theme.NovaTextMuted

enum class NovaDestination(
    val route: String,
    @StringRes val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(
        route = "home",
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    FEATURES(
        route = "features",
        labelRes = R.string.nav_features,
        selectedIcon = Icons.Rounded.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome
    ),
    PRIVACY(
        route = "privacy",
        labelRes = R.string.nav_privacy,
        selectedIcon = Icons.Rounded.Shield,
        unselectedIcon = Icons.Outlined.Shield
    ),
    CONTACT(
        route = "contact",
        labelRes = R.string.nav_contact,
        selectedIcon = Icons.Rounded.Mail,
        unselectedIcon = Icons.Outlined.MailOutline
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NovaApp(viewModel: NovaViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: NovaDestination.HOME.route

    fun navigateTo(destination: NovaDestination) {
        navController.navigate(destination.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 840.dp

        Scaffold(
            containerColor = NovaBgDark,
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                CenterAlignedTopAppBar(
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = NovaBgCard,
                        titleContentColor = NovaBlue
                    ),
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.nova_brand_icon),
                                contentDescription = stringResource(R.string.cd_nova_logo),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )
                            Text(
                                text = stringResource(R.string.app_name),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = NovaBlue
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            NovaPillBadge(text = NovaConstants.VERSION_TAG)
                        }
                    }
                )
            },
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar(
                        containerColor = NovaBgCard,
                        tonalElevation = 2.dp
                    ) {
                        NovaDestination.entries.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTo(dest) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = NovaBlueDark,
                                    selectedTextColor = NovaBlue,
                                    indicatorColor = NovaBlue,
                                    unselectedIconColor = NovaTextMuted,
                                    unselectedTextColor = NovaTextMuted
                                ),
                                modifier = Modifier.testTag("nav_tab_${dest.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        containerColor = NovaBgCard,
                        modifier = Modifier
                            .statusBarsPadding()
                            .navigationBarsPadding()
                    ) {
                        NovaDestination.entries.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTo(dest) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = NovaBlueDark,
                                    selectedTextColor = NovaBlue,
                                    indicatorColor = NovaBlue,
                                    unselectedIconColor = NovaTextMuted,
                                    unselectedTextColor = NovaTextMuted
                                ),
                                modifier = Modifier.testTag("rail_tab_${dest.route}")
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = NovaDestination.HOME.route,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(NovaDestination.HOME.route) {
                        HomeScreen(
                            uiState = uiState,
                            onNavigateToContact = { navigateTo(NovaDestination.CONTACT) },
                            onNavigateToFeatures = { navigateTo(NovaDestination.FEATURES) },
                            onNavigateToPrivacy = { navigateTo(NovaDestination.PRIVACY) },
                            onPlatformSelected = viewModel::onPlatformSelected,
                            onShareStatusUpdated = viewModel::onShareStatusUpdated
                        )
                    }
                    composable(NovaDestination.FEATURES.route) {
                        FeaturesScreen(
                            uiState = uiState,
                            onAndroidProfileChanged = viewModel::onAndroidProfileChanged,
                            onMediaQualityChanged = viewModel::onMediaQualityChanged,
                            onRoadmapFilterChanged = viewModel::onRoadmapFilterChanged
                        )
                    }
                    composable(NovaDestination.PRIVACY.route) {
                        PrivacyScreen(
                            uiState = uiState,
                            onConsentChanged = viewModel::onConsentChanged,
                            onFaqSearchChanged = viewModel::onFaqSearchChanged,
                            onToggleFaq = viewModel::onToggleFaq
                        )
                    }
                    composable(NovaDestination.CONTACT.route) {
                        ContactScreen(
                            uiState = uiState,
                            onMessageChanged = viewModel::onContactMessageChanged,
                            onTemplateSelected = viewModel::onTemplateSelected,
                            onClearMessage = viewModel::onClearMessage,
                            onValidateAndGetMessage = viewModel::validatedContactMessage,
                            onFeedback = viewModel::setContactFeedback
                        )
                    }
                }
            }
        }
    }
}
