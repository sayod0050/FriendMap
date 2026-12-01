package com.ss.friendmap.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ss.friendmap.localization.AppStringsProvider
import com.ss.friendmap.ui.screens.friends.FriendsScreen
import com.ss.friendmap.ui.screens.friends.FriendsViewModel
import com.ss.friendmap.ui.screens.groups.GroupsScreen
import com.ss.friendmap.ui.screens.groups.GroupsViewModel
import com.ss.friendmap.ui.screens.map.MapScreen
import com.ss.friendmap.ui.screens.map.MapViewModel
import com.ss.friendmap.ui.screens.meetups.MeetupsScreen
import com.ss.friendmap.ui.screens.meetups.MeetupsViewModel
import com.ss.friendmap.ui.screens.profile.ProfileScreen
import com.ss.friendmap.ui.screens.profile.ProfileViewModel
import com.ss.friendmap.ui.screens.splash.SplashScreen
import com.ss.friendmap.ui.screens.welcome.WelcomeScreen
import com.ss.friendmap.ui.theme.NavyDeep

@Composable
fun FriendMapNavGraph() {
    val rootNavController = rememberNavController()
    val profileViewModel: ProfileViewModel = viewModel()
    val profileState by profileViewModel.uiState.collectAsState()
    val strings = AppStringsProvider.getStrings(profileState.selectedLanguage)

    NavHost(
        navController = rootNavController,
        startDestination = FriendMapRoutes.SPLASH,
        enterTransition = { fadeIn() },
        exitTransition = { fadeOut() }
    ) {
        composable(FriendMapRoutes.SPLASH) {
            SplashScreen(
                onFinished = {
                    rootNavController.navigate(FriendMapRoutes.WELCOME) {
                        popUpTo(FriendMapRoutes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(FriendMapRoutes.WELCOME) {
            WelcomeScreen(
                strings = strings,
                onEnterApp = {
                    rootNavController.navigate(FriendMapRoutes.MAIN) {
                        popUpTo(FriendMapRoutes.WELCOME) { inclusive = true }
                    }
                }
            )
        }

        composable(FriendMapRoutes.MAIN) {
            MainShell(
                profileViewModel = profileViewModel,
                onLogoutToWelcome = {
                    rootNavController.navigate(FriendMapRoutes.WELCOME) {
                        popUpTo(FriendMapRoutes.MAIN) { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
private fun MainShell(
    profileViewModel: ProfileViewModel,
    onLogoutToWelcome: () -> Unit
) {
    val tabNavController = rememberNavController()
    val backStackEntry by tabNavController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val profileState by profileViewModel.uiState.collectAsState()
    val strings = AppStringsProvider.getStrings(profileState.selectedLanguage)

    // Keep ViewModels scoped to MainShell so screen state persists smoothly across tab switches
    val mapViewModel: MapViewModel = viewModel()
    val friendsViewModel: FriendsViewModel = viewModel()
    val groupsViewModel: GroupsViewModel = viewModel()
    val meetupsViewModel: MeetupsViewModel = viewModel()

    Scaffold(
        containerColor = NavyDeep,
        bottomBar = {
            FriendMapBottomBar(
                currentRoute = currentRoute,
                strings = strings,
                onSelectTab = { tab ->
                    tabNavController.navigate(tab.route) {
                        popUpTo(tabNavController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(innerPadding)
        ) {
            NavHost(
                navController = tabNavController,
                startDestination = MainTab.MAP.route,
                enterTransition = { fadeIn() },
                exitTransition = { fadeOut() }
            ) {
                composable(MainTab.MAP.route) {
                    MapScreen(strings = strings, viewModel = mapViewModel)
                }
                composable(MainTab.FRIENDS.route) {
                    FriendsScreen(strings = strings, viewModel = friendsViewModel)
                }
                composable(MainTab.GROUPS.route) {
                    GroupsScreen(strings = strings, viewModel = groupsViewModel)
                }
                composable(MainTab.MEETUPS.route) {
                    MeetupsScreen(strings = strings, viewModel = meetupsViewModel)
                }
                composable(MainTab.PROFILE.route) {
                    ProfileScreen(
                        state = profileState,
                        strings = strings,
                        onLanguageSelected = profileViewModel::setLanguage,
                        onOpenSettings = profileViewModel::setSettingsSheetOpen,
                        onOpenAbout = profileViewModel::setAboutDialogOpen,
                        onOpenQrFullscreen = profileViewModel::setQrFullscreen,
                        onToggleNotifications = profileViewModel::toggleNotificationsPreview,
                        onShowFeedback = profileViewModel::showFeedback,
                        onClearFeedback = profileViewModel::clearFeedback,
                        onLogoutToWelcome = onLogoutToWelcome
                    )
                }
            }
        }
    }
}
