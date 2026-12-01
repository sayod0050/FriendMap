package com.ss.friendmap.ui.screens.map

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.LocationOff
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.ShareLocation
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.StopCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ss.friendmap.data.models.DemoFriend
import com.ss.friendmap.data.models.DemoMeetup
import com.ss.friendmap.data.models.SharingDuration
import com.ss.friendmap.localization.FriendMapStrings
import com.ss.friendmap.ui.components.AvatarBadge
import com.ss.friendmap.ui.components.DemoBanner
import com.ss.friendmap.ui.components.GlassCard
import com.ss.friendmap.ui.components.GradientPrimaryButton
import com.ss.friendmap.ui.components.StatusBadge
import com.ss.friendmap.ui.theme.AccentBlue
import com.ss.friendmap.ui.theme.AccentBlueBright
import com.ss.friendmap.ui.theme.AccentPurple
import com.ss.friendmap.ui.theme.AccentPurpleBright
import com.ss.friendmap.ui.theme.NavyBorder
import com.ss.friendmap.ui.theme.NavyDeep
import com.ss.friendmap.ui.theme.NavySurface
import com.ss.friendmap.ui.theme.NavySurfaceCard
import com.ss.friendmap.ui.theme.NavySurfaceElevated
import com.ss.friendmap.ui.theme.StatusAmber
import com.ss.friendmap.ui.theme.StatusEmerald
import com.ss.friendmap.ui.theme.StatusRose
import com.ss.friendmap.ui.theme.TextMuted
import com.ss.friendmap.ui.theme.TextPrimary
import com.ss.friendmap.ui.theme.TextSecondary
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    strings: FriendMapStrings,
    viewModel: MapViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NavyDeep)
    ) {
        // Interactive Dark Vector Map Canvas (Phase 1 DEMO Layout — no GPS permission requested)
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        viewModel.updatePan(dragAmount.x, dragAmount.y)
                    }
                }
        ) {
            val widthPx = constraints.maxWidth.toFloat()
            val heightPx = constraints.maxHeight.toFloat()
            val density = LocalDensity.current

            Canvas(modifier = Modifier.fillMaxSize()) {
                // Base dark navy map gradient
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFF121F40), NavyDeep),
                        center = Offset(size.width / 2f + state.panOffsetX, size.height / 2f + state.panOffsetY),
                        radius = size.maxDimension * 0.75f
                    )
                )

                val spacing = 72f * state.zoomLevel
                val offsetX = ((state.panOffsetX % spacing) + spacing) % spacing
                val offsetY = ((state.panOffsetY % spacing) + spacing) % spacing

                // Subtle coordinate grid
                var x = offsetX
                while (x < size.width) {
                    drawLine(
                        color = NavyBorder.copy(alpha = 0.28f),
                        start = Offset(x, 0f),
                        end = Offset(x, size.height),
                        strokeWidth = 1f
                    )
                    x += spacing
                }
                var y = offsetY
                while (y < size.height) {
                    drawLine(
                        color = NavyBorder.copy(alpha = 0.28f),
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = 1f
                    )
                    y += spacing
                }

                // Stylized dark-mode road arteries
                val cx = size.width / 2f + state.panOffsetX
                val cy = size.height / 2f + state.panOffsetY
                drawLine(
                    color = AccentBlue.copy(alpha = 0.20f),
                    start = Offset(0f, cy - 120f * state.zoomLevel),
                    end = Offset(size.width, cy + 90f * state.zoomLevel),
                    strokeWidth = 6f * state.zoomLevel
                )
                drawLine(
                    color = AccentPurple.copy(alpha = 0.18f),
                    start = Offset(cx - 80f * state.zoomLevel, 0f),
                    end = Offset(cx + 110f * state.zoomLevel, size.height),
                    strokeWidth = 5f * state.zoomLevel
                )

                // Demo privacy radius ring
                drawCircle(
                    color = AccentBlue.copy(alpha = 0.16f),
                    radius = 115f * state.zoomLevel,
                    center = Offset(cx, cy),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(
                        width = 2.5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f))
                    )
                )
            }

            // Center User Anchor (OFF by default)
            val userAnchorX = (widthPx / 2f + state.panOffsetX).roundToInt()
            val userAnchorY = (heightPx / 2f + state.panOffsetY).roundToInt()
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .offset {
                        with(density) {
                            IntOffset(
                                x = userAnchorX - 24.dp.roundToPx(),
                                y = userAnchorY - 24.dp.roundToPx()
                            )
                        }
                    }
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(
                                if (state.sharingSession.isActive) StatusEmerald else NavySurfaceCard
                            )
                            .border(
                                2.dp,
                                if (state.sharingSession.isActive) Color.White else AccentBlueBright,
                                CircleShape
                            )
                    ) {
                        Text(
                            text = "YOU",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Surface(
                        color = NavyDeep.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = if (state.sharingSession.isActive) "DEMO SHARING" else "DEMO • OFF",
                            fontSize = 9.sp,
                            color = if (state.sharingSession.isActive) StatusEmerald else TextMuted,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            // DEMO Friend Markers (explicitly marked DEMO)
            state.demoFriendsOnMap.forEach { friend ->
                val fx = (widthPx / 2f + (friend.mapXFraction - 0.5f) * widthPx * state.zoomLevel + state.panOffsetX).roundToInt()
                val fy = (heightPx / 2f + (friend.mapYFraction - 0.5f) * heightPx * state.zoomLevel + state.panOffsetY).roundToInt()
                DemoFriendMarker(
                    friend = friend,
                    onClick = { viewModel.selectFriend(friend) },
                    modifier = Modifier.offset {
                        with(density) {
                            IntOffset(
                                x = fx - 34.dp.roundToPx(),
                                y = fy - 34.dp.roundToPx()
                            )
                        }
                    }
                )
            }

            // DEMO Meetup Markers
            state.demoMeetupsOnMap.forEach { meetup ->
                val mx = (widthPx / 2f + (meetup.mapXFraction - 0.5f) * widthPx * state.zoomLevel + state.panOffsetX).roundToInt()
                val my = (heightPx / 2f + (meetup.mapYFraction - 0.5f) * heightPx * state.zoomLevel + state.panOffsetY).roundToInt()
                DemoMeetupMarker(
                    meetup = meetup,
                    onClick = { viewModel.selectMeetup(meetup) },
                    modifier = Modifier.offset {
                        with(density) {
                            IntOffset(
                                x = mx - 24.dp.roundToPx(),
                                y = my - 24.dp.roundToPx()
                            )
                        }
                    }
                )
            }
        }

        // Top Overlay: DEMO Banner + Sharing Status Pill
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            DemoBanner(
                title = strings.demoBannerTitle,
                subtitle = strings.demoBannerSubtitle
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(NavySurface.copy(alpha = 0.92f))
                    .border(1.dp, NavyBorder, RoundedCornerShape(14.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (state.sharingSession.isActive) Icons.Rounded.ShareLocation else Icons.Rounded.LocationOff,
                        contentDescription = null,
                        tint = if (state.sharingSession.isActive) StatusEmerald else TextMuted,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = if (state.sharingSession.isActive) strings.sharingDemoActive else strings.sharingOffDefault,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (state.sharingSession.isActive) StatusEmerald else TextPrimary
                        )
                        Text(
                            text = state.sharingSession.lastUploadLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                    }
                }
                StatusBadge(
                    text = "DEMO",
                    color = StatusAmber
                )
            }
        }

        // Right Side Map Zoom & Center Controls
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 14.dp)
        ) {
            MapControlButton(icon = Icons.Rounded.Add, contentDescription = "Zoom in") {
                viewModel.zoomIn()
            }
            MapControlButton(icon = Icons.Rounded.Remove, contentDescription = "Zoom out") {
                viewModel.zoomOut()
            }
            MapControlButton(icon = Icons.Rounded.MyLocation, contentDescription = "Center map") {
                viewModel.centerOnDemoPosition()
            }
        }

        // Bottom Area: Selected Marker Card + Primary Sharing Action
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            AnimatedVisibility(visible = state.selectedFriend != null) {
                state.selectedFriend?.let { friend ->
                    GlassCard {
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
                                    text = "${friend.demoAreaLabel} • ${friend.lastLocationUpdate ?: "No update"}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextSecondary
                                )
                                Text(
                                    text = friend.onlineStatus.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = TextMuted
                                )
                            }
                            IconButton(onClick = { viewModel.selectFriend(null) }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Close", tint = TextMuted)
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(visible = state.selectedMeetup != null) {
                state.selectedMeetup?.let { meetup ->
                    GlassCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(AccentPurple.copy(alpha = 0.20f))
                            ) {
                                Icon(Icons.Rounded.Event, contentDescription = null, tint = AccentPurpleBright)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(meetup.title, style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    StatusBadge(text = "DEMO", color = StatusAmber)
                                }
                                Text(
                                    text = "${meetup.meetingPointName} • ${meetup.dateLabel} at ${meetup.timeLabel}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextSecondary
                                )
                            }
                            IconButton(onClick = { viewModel.selectMeetup(null) }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Close", tint = TextMuted)
                            }
                        }
                    }
                }
            }

            if (state.sharingSession.isActive) {
                GlassCard {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column {
                                Text(
                                    text = "Audience: ${state.sharingSession.audienceSummary}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Remaining: ${state.sharingSession.remainingLabel}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = StatusEmerald
                                )
                            }
                            StatusBadge(text = "DEMO", color = StatusAmber)
                        }
                        Button(
                            onClick = { viewModel.stopSharingImmediately() },
                            colors = ButtonDefaults.buttonColors(containerColor = StatusRose),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Icon(Icons.Rounded.StopCircle, contentDescription = null, tint = TextPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(strings.stopSharing, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            } else {
                GradientPrimaryButton(
                    text = strings.startSharingPreview,
                    icon = Icons.Rounded.ShareLocation,
                    onClick = { viewModel.setConsentPreviewOpen(true) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }

    if (state.showConsentPreviewSheet) {
        ModalBottomSheet(
            onDismissRequest = { viewModel.setConsentPreviewOpen(false) },
            containerColor = NavySurface
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Shield, contentDescription = null, tint = StatusEmerald)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Temporary Sharing Consent (DEMO)",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                }

                Text(
                    text = "Location sharing is OFF by default. In Phase 5+, starting a session will ask for foreground location permission and share only with your chosen audience until the timer ends or you press Stop Sharing.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )

                Text("Select Duration", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SharingDuration.entries.forEach { duration ->
                        FilterChip(
                            selected = state.selectedDuration == duration,
                            onClick = { viewModel.selectDuration(duration) },
                            label = { Text(duration.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = AccentBlue.copy(alpha = 0.24f),
                                selectedLabelColor = AccentBlueBright
                            )
                        )
                    }
                }

                Text("Select Audience (DEMO)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Best Friends (DEMO)", "Subhon K. (DEMO)", "School Friends (DEMO)").forEach { label ->
                        FilterChip(
                            selected = state.selectedAudienceLabel == label,
                            onClick = { viewModel.selectAudience(label) },
                            label = { Text(label.removeSuffix(" (DEMO)")) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = AccentPurple.copy(alpha = 0.24f),
                                selectedLabelColor = AccentPurpleBright
                            )
                        )
                    }
                }

                GradientPrimaryButton(
                    text = "Confirm DEMO Preview (No GPS)",
                    onClick = { viewModel.startDemoSharingPreview() },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}

@Composable
private fun DemoFriendMarker(
    friend: DemoFriend,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(friend.avatarColor.copy(alpha = 0.20f))
                .padding(4.dp)
        ) {
            AvatarBadge(
                initials = friend.initials,
                accentColor = friend.avatarColor,
                isSharingLocation = true,
                size = 40.dp
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Surface(
            color = NavyDeep.copy(alpha = 0.90f),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, NavyBorder)
        ) {
            Text(
                text = "${friend.displayName.substringBefore(" ")} • DEMO",
                fontSize = 10.sp,
                color = TextPrimary,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
private fun DemoMeetupMarker(
    meetup: DemoMeetup,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(AccentPurple)
                .border(2.dp, Color.White, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Rounded.Event,
                contentDescription = meetup.title,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }
        Surface(
            color = NavyDeep.copy(alpha = 0.88f),
            shape = RoundedCornerShape(6.dp)
        ) {
            Text(
                text = "Meetup (DEMO)",
                fontSize = 9.sp,
                color = AccentPurpleBright,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
            )
        }
    }
}

@Composable
private fun MapControlButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = NavySurface.copy(alpha = 0.94f),
        border = BorderStroke(1.dp, NavyBorder),
        modifier = Modifier.size(44.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = TextPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
