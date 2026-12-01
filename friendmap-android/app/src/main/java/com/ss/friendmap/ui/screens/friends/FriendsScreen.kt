package com.ss.friendmap.ui.screens.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AlternateEmail
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material.icons.rounded.PeopleOutline
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ss.friendmap.data.models.DemoFriend
import com.ss.friendmap.data.models.FriendshipStatus
import com.ss.friendmap.localization.FriendMapStrings
import com.ss.friendmap.ui.components.AvatarBadge
import com.ss.friendmap.ui.components.DemoBanner
import com.ss.friendmap.ui.components.EmptyStateCard
import com.ss.friendmap.ui.components.GlassCard
import com.ss.friendmap.ui.components.SectionHeader
import com.ss.friendmap.ui.components.StatusBadge
import com.ss.friendmap.ui.theme.AccentBlue
import com.ss.friendmap.ui.theme.AccentBlueBright
import com.ss.friendmap.ui.theme.AccentPurple
import com.ss.friendmap.ui.theme.AccentPurpleBright
import com.ss.friendmap.ui.theme.NavyBorder
import com.ss.friendmap.ui.theme.NavyDeep
import com.ss.friendmap.ui.theme.NavySurface
import com.ss.friendmap.ui.theme.NavySurfaceElevated
import com.ss.friendmap.ui.theme.StatusAmber
import com.ss.friendmap.ui.theme.StatusEmerald
import com.ss.friendmap.ui.theme.StatusSlate
import com.ss.friendmap.ui.theme.TextMuted
import com.ss.friendmap.ui.theme.TextPrimary
import com.ss.friendmap.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FriendsScreen(
    strings: FriendMapStrings,
    viewModel: FriendsViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(NavyDeep)
    ) {
        item {
            SectionHeader(
                title = strings.friendsTitle,
                subtitle = "Being friends never shares location automatically",
                actionLabel = "+ ${strings.addFriend}",
                onActionClick = { viewModel.setAddFriendSheetOpen(true) }
            )
        }

        item {
            DemoBanner(
                title = strings.demoBannerTitle,
                subtitle = "Phase 1 friend list uses DEMO records. Real friend discovery connects in Phase 3."
            )
        }

        state.statusBannerMessage?.let { msg ->
            item {
                GlassCard {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = msg,
                            style = MaterialTheme.typography.bodyMedium,
                            color = StatusEmerald,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { viewModel.clearStatusMessage() }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Dismiss", tint = TextMuted)
                        }
                    }
                }
            }
        }

        item {
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = { viewModel.updateSearchQuery(it) },
                leadingIcon = {
                    Icon(Icons.Rounded.Search, contentDescription = null, tint = TextMuted)
                },
                placeholder = {
                    Text(strings.searchFriendsHint, color = TextMuted)
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FriendsFilter.entries.forEach { filter ->
                    val label = if (filter == FriendsFilter.PENDING && state.pendingCount > 0) {
                        "${filter.label} (${state.pendingCount})"
                    } else {
                        filter.label
                    }
                    FilterChip(
                        selected = state.selectedFilter == filter,
                        onClick = { viewModel.selectFilter(filter) },
                        label = { Text(label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = AccentBlue.copy(alpha = 0.24f),
                            selectedLabelColor = AccentBlueBright
                        )
                    )
                }
            }
        }

        if (state.visibleFriends.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Rounded.PeopleOutline,
                    title = "No matching friends",
                    description = "Try clearing your search filter or preview the 4 Add Friend methods."
                )
            }
        } else {
            items(state.visibleFriends, key = { it.id }) { friend ->
                FriendListCard(
                    friend = friend,
                    onAccept = { viewModel.acceptPendingFriend(friend.id) },
                    onReject = { viewModel.rejectPendingFriend(friend.id) }
                )
            }
        }
    }

    if (state.showAddFriendSheet) {
        ModalBottomSheet(
            onDismissRequest = { viewModel.setAddFriendSheetOpen(false) },
            containerColor = NavySurface
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.PersonAdd, contentDescription = null, tint = AccentBlueBright)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Add Friends — 4 Discovery Methods",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                }
                Text(
                    text = "Phase 1 UI preview. Full Firebase search, QR scanning, and revocable invite tokens activate in Phase 3.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMuted
                )

                DiscoveryMethodRow(
                    icon = Icons.Rounded.AlternateEmail,
                    title = "1. Exact Username Search",
                    subtitle = "Search exact handles like @sayod123 without exposing email or GPS."
                )
                DiscoveryMethodRow(
                    icon = Icons.Rounded.QrCode2,
                    title = "2. Personal QR Code",
                    subtitle = "Display or scan a personal QR invitation (never contains location or password)."
                )
                DiscoveryMethodRow(
                    icon = Icons.Rounded.Link,
                    title = "3. Revocable Invitation Link",
                    subtitle = "Share time-limited invite links via WhatsApp, Telegram, SMS, or Email."
                )
                DiscoveryMethodRow(
                    icon = Icons.Rounded.Badge,
                    title = "4. Unique FriendMap ID",
                    subtitle = "Look up friends using their FriendMap ID (e.g. FM-SS-7429)."
                )

                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun FriendListCard(
    friend: DemoFriend,
    onAccept: () -> Unit,
    onReject: () -> Unit
) {
    GlassCard {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                AvatarBadge(
                    initials = friend.initials,
                    accentColor = friend.avatarColor,
                    isSharingLocation = friend.isSharingLocation
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = friend.displayName,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        StatusBadge(text = "DEMO", color = StatusAmber)
                    }
                    Text(
                        text = "${friend.username} • ${friend.friendMapId}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Text(
                        text = friend.onlineStatus.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = TextMuted
                    )
                }
            }

            if (friend.friendshipStatus == FriendshipStatus.PENDING_INCOMING) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onAccept,
                        colors = ButtonDefaults.buttonColors(containerColor = AccentBlue),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Accept")
                    }
                    OutlinedButton(
                        onClick = onReject,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Decline")
                    }
                }
            } else {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    StatusBadge(
                        text = if (friend.isSharingLocation) "Sharing Location (DEMO)" else "Location Hidden",
                        color = if (friend.isSharingLocation) StatusEmerald else StatusSlate
                    )
                    if (friend.lastLocationUpdate != null) {
                        Text(
                            text = friend.lastLocationUpdate,
                            style = MaterialTheme.typography.labelMedium,
                            color = TextMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DiscoveryMethodRow(
    icon: ImageVector,
    title: String,
    subtitle: String
) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(NavySurfaceElevated)
            .border(1.dp, NavyBorder, RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(AccentPurple.copy(alpha = 0.20f))
        ) {
            Icon(icon, contentDescription = null, tint = AccentPurpleBright, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Spacer(modifier = Modifier.height(2.dp))
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        }
    }
}
