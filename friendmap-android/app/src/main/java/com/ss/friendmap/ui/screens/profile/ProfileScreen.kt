package com.ss.friendmap.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Logout
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.ss.friendmap.app.AppInfo
import com.ss.friendmap.localization.AppLanguage
import com.ss.friendmap.localization.FriendMapStrings
import com.ss.friendmap.ui.components.AvatarBadge
import com.ss.friendmap.ui.components.DemoBanner
import com.ss.friendmap.ui.components.DemoQrPreviewBox
import com.ss.friendmap.ui.components.FriendMapLogo
import com.ss.friendmap.ui.components.GlassCard
import com.ss.friendmap.ui.components.SSDeveloperBadge
import com.ss.friendmap.ui.components.SectionHeader
import com.ss.friendmap.ui.components.StatusBadge
import com.ss.friendmap.ui.theme.AccentBlue
import com.ss.friendmap.ui.theme.AccentBlueBright
import com.ss.friendmap.ui.theme.AccentPurpleBright
import com.ss.friendmap.ui.theme.NavyBorder
import com.ss.friendmap.ui.theme.NavyDeep
import com.ss.friendmap.ui.theme.NavySurface
import com.ss.friendmap.ui.theme.NavySurfaceElevated
import com.ss.friendmap.ui.theme.StatusAmber
import com.ss.friendmap.ui.theme.StatusEmerald
import com.ss.friendmap.ui.theme.StatusRose
import com.ss.friendmap.ui.theme.TextMuted
import com.ss.friendmap.ui.theme.TextPrimary
import com.ss.friendmap.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    state: ProfileUiState,
    strings: FriendMapStrings,
    onLanguageSelected: (AppLanguage) -> Unit,
    onOpenSettings: (Boolean) -> Unit,
    onOpenAbout: (Boolean) -> Unit,
    onOpenQrFullscreen: (Boolean) -> Unit,
    onToggleNotifications: () -> Unit,
    onShowFeedback: (String) -> Unit,
    onClearFeedback: () -> Unit,
    onLogoutToWelcome: () -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(NavyDeep)
    ) {
        item {
            SectionHeader(
                title = strings.profileTitle,
                subtitle = AppInfo.OFFICIAL_CREDIT
            )
        }

        item {
            DemoBanner(
                title = strings.demoBannerTitle,
                subtitle = "Demo profile card. Real Firebase account management connects in Phase 2."
            )
        }

        state.feedbackMessage?.let { msg ->
            item {
                GlassCard {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(msg, style = MaterialTheme.typography.bodyMedium, color = StatusEmerald, modifier = Modifier.weight(1f))
                        IconButton(onClick = onClearFeedback) {
                            Icon(Icons.Rounded.Close, contentDescription = "Dismiss", tint = TextMuted)
                        }
                    }
                }
            }
        }

        // Identity Card
        item {
            GlassCard {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AvatarBadge(
                        initials = state.profile.initials,
                        accentColor = state.profile.avatarColor,
                        size = 58.dp
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = state.profile.displayName,
                                style = MaterialTheme.typography.titleLarge,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            StatusBadge(text = "DEMO", color = StatusAmber)
                        }
                        Text(
                            text = state.profile.username,
                            style = MaterialTheme.typography.bodyMedium,
                            color = AccentBlueBright
                        )
                        Text(
                            text = "FriendMap ID: ${state.profile.friendMapId}",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextMuted
                        )
                    }
                }
            }
        }

        // Personal QR Code & Invite Link Preview
        item {
            GlassCard {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.QrCode2, contentDescription = null, tint = AccentPurpleBright)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Personal QR Code (DEMO)", style = MaterialTheme.typography.titleMedium)
                        }
                        TextButton(onClick = { onOpenQrFullscreen(true) }) {
                            Text("Enlarge", color = AccentBlueBright)
                        }
                    }

                    DemoQrPreviewBox(seedText = state.profile.inviteCode)

                    Text(
                        text = "Contains FriendMap ID only — never GPS coordinates or credentials.",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextMuted
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(NavySurfaceElevated)
                            .border(1.dp, NavyBorder, RoundedCornerShape(12.dp))
                            .clickable {
                                onShowFeedback("DEMO invite link preview: https://friendmap.app/invite/${state.profile.inviteCode}")
                            }
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Shareable Invitation Link (DEMO)", style = MaterialTheme.typography.labelLarge)
                            Text(
                                text = "friendmap.app/invite/${state.profile.inviteCode}",
                                style = MaterialTheme.typography.labelMedium,
                                color = AccentBlueBright
                            )
                        }
                        Icon(Icons.Rounded.Share, contentDescription = null, tint = AccentBlueBright)
                    }
                }
            }
        }

        // Quick Language Selector
        item {
            GlassCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Language, contentDescription = null, tint = AccentBlueBright)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.languageLabel, style = MaterialTheme.typography.titleMedium)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppLanguage.entries.forEach { language ->
                            FilterChip(
                                selected = state.selectedLanguage == language,
                                onClick = { onLanguageSelected(language) },
                                label = { Text(language.nativeName) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AccentBlue.copy(alpha = 0.24f),
                                    selectedLabelColor = AccentBlueBright
                                )
                            )
                        }
                    }
                }
            }
        }

        // Settings, About & Logout Rows
        item {
            GlassCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ProfileActionRow(
                        icon = Icons.Rounded.Settings,
                        title = strings.settings,
                        subtitle = "Privacy, notifications, permissions & theme",
                        onClick = { onOpenSettings(true) }
                    )
                    ProfileActionRow(
                        icon = Icons.Rounded.Info,
                        title = strings.aboutFriendMap,
                        subtitle = AppInfo.OFFICIAL_CREDIT,
                        onClick = { onOpenAbout(true) }
                    )
                    ProfileActionRow(
                        icon = Icons.Rounded.Logout,
                        title = strings.logout,
                        subtitle = "Return to Welcome Screen",
                        tint = StatusRose,
                        onClick = onLogoutToWelcome
                    )
                }
            }
        }

        item {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                SSDeveloperBadge()
            }
        }
    }

    if (state.showSettingsSheet) {
        ModalBottomSheet(
            onDismissRequest = { onOpenSettings(false) },
            containerColor = NavySurface
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text(strings.settings, style = MaterialTheme.typography.titleLarge, color = TextPrimary)

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(NavySurfaceElevated)
                        .padding(14.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Notifications, contentDescription = null, tint = AccentBlueBright)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text("Meetup & Request Alerts (Preview)", style = MaterialTheme.typography.titleMedium)
                            Text("FCM push notifications connect in Phase 8", style = MaterialTheme.typography.labelMedium, color = TextMuted)
                        }
                    }
                    Switch(
                        checked = state.notificationsEnabledPreview,
                        onCheckedChange = { onToggleNotifications() }
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(NavySurfaceElevated)
                        .padding(14.dp)
                ) {
                    Icon(Icons.Rounded.Shield, contentDescription = null, tint = StatusEmerald)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("Location Permission Status", style = MaterialTheme.typography.titleMedium)
                        Text("Not requested in Phase 1. Foreground-only in Phase 5.", style = MaterialTheme.typography.labelMedium, color = StatusEmerald)
                    }
                }

                ProfileActionRow(
                    icon = Icons.Rounded.Info,
                    title = strings.aboutFriendMap,
                    subtitle = "${AppInfo.OFFICIAL_CREDIT} • v${AppInfo.VERSION_NAME}",
                    onClick = {
                        onOpenSettings(false)
                        onOpenAbout(true)
                    }
                )
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }

    if (state.showAboutDialog) {
        AlertDialog(
            onDismissRequest = { onOpenAbout(false) },
            containerColor = NavySurface,
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    FriendMapLogo(size = 42.dp, animatedPulse = false)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(AppInfo.APP_NAME, color = TextPrimary)
                        Text("v${AppInfo.VERSION_NAME}", style = MaterialTheme.typography.labelMedium, color = AccentBlueBright)
                    }
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = AppInfo.TAGLINE,
                        style = MaterialTheme.typography.titleMedium,
                        color = AccentPurpleBright
                    )
                    Text(
                        text = "FriendMap is a private friend location-sharing and meetup coordination Android application built around voluntary, visible, temporary sharing.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    SSDeveloperBadge()
                }
            },
            confirmButton = {
                TextButton(onClick = { onOpenAbout(false) }) {
                    Text("OK", color = AccentBlueBright)
                }
            }
        )
    }

    if (state.showQrFullscreen) {
        AlertDialog(
            onDismissRequest = { onOpenQrFullscreen(false) },
            containerColor = NavySurface,
            title = { Text("Personal QR Invitation (DEMO)", color = TextPrimary) },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    DemoQrPreviewBox(seedText = state.profile.inviteCode, size = 210.dp)
                    Text(state.profile.username, style = MaterialTheme.typography.titleMedium, color = AccentBlueBright)
                    Text("FriendMap ID: ${state.profile.friendMapId}", style = MaterialTheme.typography.labelMedium, color = TextMuted)
                }
            },
            confirmButton = {
                TextButton(onClick = { onOpenQrFullscreen(false) }) {
                    Text("Close", color = AccentBlueBright)
                }
            }
        )
    }
}

@Composable
private fun ProfileActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    tint: androidx.compose.ui.graphics.Color = AccentBlueBright,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(NavySurfaceElevated)
            .clickable(onClick = onClick)
            .padding(14.dp)
    ) {
        Icon(icon, contentDescription = null, tint = tint)
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Text(subtitle, style = MaterialTheme.typography.labelMedium, color = TextMuted)
        }
    }
}
