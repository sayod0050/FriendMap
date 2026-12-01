package com.ss.friendmap.ui.screens.meetups

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ss.friendmap.data.models.DemoMeetup
import com.ss.friendmap.data.models.MeetupRsvp
import com.ss.friendmap.localization.FriendMapStrings
import com.ss.friendmap.ui.components.DemoBanner
import com.ss.friendmap.ui.components.EmptyStateCard
import com.ss.friendmap.ui.components.GlassCard
import com.ss.friendmap.ui.components.SectionHeader
import com.ss.friendmap.ui.components.StatusBadge
import com.ss.friendmap.ui.theme.AccentBlue
import com.ss.friendmap.ui.theme.AccentBlueBright
import com.ss.friendmap.ui.theme.AccentPurple
import com.ss.friendmap.ui.theme.AccentPurpleBright
import com.ss.friendmap.ui.theme.NavyDeep
import com.ss.friendmap.ui.theme.NavySurface
import com.ss.friendmap.ui.theme.StatusAmber
import com.ss.friendmap.ui.theme.StatusEmerald
import com.ss.friendmap.ui.theme.TextMuted
import com.ss.friendmap.ui.theme.TextPrimary
import com.ss.friendmap.ui.theme.TextSecondary

@Composable
fun MeetupsScreen(
    strings: FriendMapStrings,
    viewModel: MeetupsViewModel = viewModel()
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
                title = strings.meetupsTitle,
                subtitle = "Voluntary check-in never reveals your live GPS location",
                actionLabel = "+ ${strings.createMeetup}",
                onActionClick = { viewModel.setCreateDialogOpen(true) }
            )
        }

        item {
            DemoBanner(
                title = strings.demoBannerTitle,
                subtitle = "Phase 1 meetup cards use DEMO points. Interactive map pin picker connects in Phase 7."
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

        if (state.meetups.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Rounded.Event,
                    title = "No meetups scheduled",
                    description = "Create a meetup to share a meeting point without sharing live GPS."
                )
            }
        } else {
            items(state.meetups, key = { it.id }) { meetup ->
                MeetupCard(
                    meetup = meetup,
                    strings = strings,
                    onToggleCheckIn = { viewModel.toggleCheckIn(meetup.id) },
                    onUpdateRsvp = { rsvp -> viewModel.updateRsvp(meetup.id, rsvp) }
                )
            }
        }
    }

    if (state.showCreateDialog) {
        var title by remember { mutableStateOf("") }
        var point by remember { mutableStateOf("") }
        var date by remember { mutableStateOf("Fri, Dec 11") }
        var time by remember { mutableStateOf("18:30") }

        AlertDialog(
            onDismissRequest = { viewModel.setCreateDialogOpen(false) },
            containerColor = NavySurface,
            title = { Text("Create Meetup (DEMO)", color = TextPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Meetup Title (e.g. Friends Meeting)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = point,
                        onValueChange = { point = it },
                        label = { Text("Meeting Point Label") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = date,
                            onValueChange = { date = it },
                            label = { Text("Date") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = time,
                            onValueChange = { time = it },
                            label = { Text("Time") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { viewModel.createDemoMeetup(title, point, date, time) },
                    enabled = title.isNotBlank()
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
}

@Composable
private fun MeetupCard(
    meetup: DemoMeetup,
    strings: FriendMapStrings,
    onToggleCheckIn: () -> Unit,
    onUpdateRsvp: (MeetupRsvp) -> Unit
) {
    GlassCard {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(AccentPurple.copy(alpha = 0.22f))
                ) {
                    Icon(Icons.Rounded.Event, contentDescription = null, tint = AccentPurpleBright)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(meetup.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Spacer(modifier = Modifier.width(6.dp))
                        StatusBadge(text = "DEMO", color = StatusAmber)
                    }
                    Text(meetup.description, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = AccentBlueBright, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(meetup.meetingPointName, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Schedule, contentDescription = null, tint = TextMuted, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("${meetup.dateLabel} • ${meetup.timeLabel}", style = MaterialTheme.typography.labelMedium, color = TextMuted)
                }
                Text("${meetup.invitedCount} invited", style = MaterialTheme.typography.labelMedium, color = TextMuted)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onToggleCheckIn,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (meetup.isCheckedIn) StatusEmerald else AccentBlue
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (meetup.isCheckedIn) strings.checkedIn else strings.checkIn)
                }

                if (meetup.rsvpStatus == MeetupRsvp.INVITED) {
                    OutlinedButton(
                        onClick = { onUpdateRsvp(MeetupRsvp.DECLINED) },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Decline")
                    }
                }
            }
        }
    }
}
