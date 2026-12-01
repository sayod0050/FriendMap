package com.ss.friendmap.ui.screens.groups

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ss.friendmap.data.models.DemoGroup
import com.ss.friendmap.localization.FriendMapStrings
import com.ss.friendmap.ui.components.DemoBanner
import com.ss.friendmap.ui.components.EmptyStateCard
import com.ss.friendmap.ui.components.GlassCard
import com.ss.friendmap.ui.components.SectionHeader
import com.ss.friendmap.ui.components.StatusBadge
import com.ss.friendmap.ui.theme.AccentBlue
import com.ss.friendmap.ui.theme.AccentBlueBright
import com.ss.friendmap.ui.theme.AccentPurple
import com.ss.friendmap.ui.theme.NavyBorder
import com.ss.friendmap.ui.theme.NavyDeep
import com.ss.friendmap.ui.theme.NavySurface
import com.ss.friendmap.ui.theme.NavySurfaceElevated
import com.ss.friendmap.ui.theme.StatusAmber
import com.ss.friendmap.ui.theme.StatusEmerald
import com.ss.friendmap.ui.theme.TextMuted
import com.ss.friendmap.ui.theme.TextPrimary
import com.ss.friendmap.ui.theme.TextSecondary

@Composable
fun GroupsScreen(
    strings: FriendMapStrings,
    viewModel: GroupsViewModel = viewModel()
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
                title = strings.groupsTitle,
                subtitle = "Group membership never auto-enables location sharing",
                actionLabel = "+ ${strings.createGroup}",
                onActionClick = { viewModel.setCreateDialogOpen(true) }
            )
        }

        item {
            DemoBanner(
                title = strings.demoBannerTitle,
                subtitle = "Sample private circles shown below. Cloud group sync connects in Phase 4."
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
                        IconButton(onClick = { viewModel.clearFeedback() }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Dismiss", tint = TextMuted)
                        }
                    }
                }
            }
        }

        if (state.groups.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Rounded.Group,
                    title = "No private groups yet",
                    description = "Create a private circle for School Friends, Family, or your Travel Group."
                )
            }
        } else {
            items(state.groups, key = { it.id }) { group ->
                GroupCard(
                    group = group,
                    onClick = { viewModel.selectGroup(group) },
                    onAcceptInvite = { viewModel.acceptGroupInvite(group.id) },
                    onDeclineInvite = { viewModel.declineOrLeaveGroup(group.id) }
                )
            }
        }
    }

    if (state.showCreateDialog) {
        var name by remember { mutableStateOf("") }
        var description by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { viewModel.setCreateDialogOpen(false) },
            containerColor = NavySurface,
            title = { Text("Create Private Group (DEMO)", color = TextPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Group Name (e.g. Family)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { viewModel.createDemoGroup(name, description) },
                    enabled = name.isNotBlank()
                ) {
                    Text("Create", color = AccentBlueBright)
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.setCreateDialogOpen(false) }) {
                    Text("Cancel", color = TextMuted)
                }
            }
        )
    }

    state.selectedGroup?.let { group ->
        AlertDialog(
            onDismissRequest = { viewModel.selectGroup(null) },
            containerColor = NavySurface,
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(group.name, color = TextPrimary, modifier = Modifier.weight(1f))
                    StatusBadge(text = "DEMO", color = StatusAmber)
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(group.description, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    Text("Members: ${group.memberCount}", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                    Text("Invite Code: ${group.inviteCode}", style = MaterialTheme.typography.labelMedium, color = AccentBlueBright)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Lock, contentDescription = null, tint = StatusEmerald, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Only approved members can view this group.",
                            style = MaterialTheme.typography.labelMedium,
                            color = StatusEmerald
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { viewModel.selectGroup(null) }) {
                    Text("Close", color = AccentBlueBright)
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.declineOrLeaveGroup(group.id) }) {
                    Text(if (group.isOwner) "Delete Group" else "Leave Group", color = StatusAmber)
                }
            }
        )
    }
}

@Composable
private fun GroupCard(
    group: DemoGroup,
    onClick: () -> Unit,
    onAcceptInvite: () -> Unit,
    onDeclineInvite: () -> Unit
) {
    GlassCard(onClick = onClick) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Brush.linearGradient(listOf(AccentBlue, AccentPurple)))
                ) {
                    Icon(Icons.Rounded.Group, contentDescription = null, tint = TextPrimary)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(group.name, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Spacer(modifier = Modifier.width(6.dp))
                        StatusBadge(text = "DEMO", color = StatusAmber)
                    }
                    Text(group.description, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy((-8).dp)) {
                    group.memberInitials.take(4).forEach { initials ->
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(NavySurfaceElevated)
                                .border(1.dp, NavyBorder, CircleShape)
                        ) {
                            Text(initials, style = MaterialTheme.typography.labelSmall, color = TextPrimary)
                        }
                    }
                }
                Text(
                    text = "${group.memberCount} members • ${group.inviteCode}",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextMuted
                )
            }

            if (group.isPendingInvite) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onAcceptInvite,
                        colors = ButtonDefaults.buttonColors(containerColor = AccentBlue),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Join Group")
                    }
                    OutlinedButton(
                        onClick = onDeclineInvite,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Decline")
                    }
                }
            }
        }
    }
}
