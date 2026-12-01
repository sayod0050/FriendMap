package com.ss.friendmap.data.models

import androidx.compose.ui.graphics.Color

enum class OnlineStatus(val label: String) {
    JUST_NOW("Last active just now"),
    RECENT("Last active 10 min ago"),
    OFFLINE("Offline")
}

enum class FriendshipStatus {
    ACCEPTED,
    PENDING_INCOMING,
    PENDING_OUTGOING
}

enum class SharingDuration(val minutes: Int, val label: String) {
    FIFTEEN_MIN(15, "15 minutes"),
    ONE_HOUR(60, "1 hour"),
    TWO_HOURS(120, "2 hours")
}

data class UserProfile(
    val id: String,
    val friendMapId: String,
    val displayName: String,
    val username: String,
    val initials: String,
    val avatarColor: Color,
    val inviteCode: String,
    val isDemo: Boolean = true
)

data class DemoFriend(
    val id: String,
    val friendMapId: String,
    val displayName: String,
    val username: String,
    val initials: String,
    val avatarColor: Color,
    val onlineStatus: OnlineStatus,
    val friendshipStatus: FriendshipStatus,
    val isSharingLocation: Boolean,
    val lastLocationUpdate: String?,
    val mapXFraction: Float,
    val mapYFraction: Float,
    val demoAreaLabel: String,
    val isDemo: Boolean = true
)

data class DemoGroup(
    val id: String,
    val name: String,
    val description: String,
    val memberCount: Int,
    val memberInitials: List<String>,
    val inviteCode: String,
    val isPendingInvite: Boolean = false,
    val isOwner: Boolean = false,
    val isDemo: Boolean = true
)

data class DemoMeetup(
    val id: String,
    val title: String,
    val description: String,
    val meetingPointName: String,
    val dateLabel: String,
    val timeLabel: String,
    val invitedCount: Int,
    val isCheckedIn: Boolean = false,
    val rsvpStatus: MeetupRsvp = MeetupRsvp.INVITED,
    val mapXFraction: Float,
    val mapYFraction: Float,
    val isDemo: Boolean = true
)

enum class MeetupRsvp {
    INVITED,
    GOING,
    DECLINED
}

data class DemoSharingSession(
    val isActive: Boolean = false,
    val duration: SharingDuration = SharingDuration.ONE_HOUR,
    val audienceSummary: String = "No audience selected",
    val remainingLabel: String = "00:00",
    val lastUploadLabel: String = "Not shared (Default OFF)",
    val isDemo: Boolean = true
)
