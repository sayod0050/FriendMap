package com.ss.friendmap.data.repositories

import com.ss.friendmap.data.models.DemoFriend
import com.ss.friendmap.data.models.DemoGroup
import com.ss.friendmap.data.models.DemoMeetup
import com.ss.friendmap.data.models.FriendshipStatus
import com.ss.friendmap.data.models.MeetupRsvp
import com.ss.friendmap.data.models.OnlineStatus
import com.ss.friendmap.data.models.UserProfile
import com.ss.friendmap.ui.theme.AccentBlue
import com.ss.friendmap.ui.theme.AccentCyan
import com.ss.friendmap.ui.theme.AccentPurple
import com.ss.friendmap.ui.theme.StatusAmber
import com.ss.friendmap.ui.theme.StatusEmerald

/**
 * Phase 1 Demonstration Repository.
 * All records are explicitly marked DEMO and never represent real user GPS locations.
 * Replaced by Firebase Authentication + Cloud Firestore repositories in Phase 2+.
 */
object DemoFriendMapRepository {

    val currentUserDemoProfile = UserProfile(
        id = "demo-user-01",
        friendMapId = "FM-SS-7429",
        displayName = "Sayod & Subhon (Demo)",
        username = "@sayod123",
        initials = "SS",
        avatarColor = AccentBlue,
        inviteCode = "FRIENDMAP-DEMO-7429",
        isDemo = true
    )

    fun initialDemoFriends(): List<DemoFriend> = listOf(
        DemoFriend(
            id = "f1",
            friendMapId = "FM-1042",
            displayName = "Subhon K.",
            username = "@subhon_dev",
            initials = "SK",
            avatarColor = AccentPurple,
            onlineStatus = OnlineStatus.JUST_NOW,
            friendshipStatus = FriendshipStatus.ACCEPTED,
            isSharingLocation = true,
            lastLocationUpdate = "DEMO • 1 min ago",
            mapXFraction = 0.34f,
            mapYFraction = 0.38f,
            demoAreaLabel = "Rudaki Park (DEMO)",
            isDemo = true
        ),
        DemoFriend(
            id = "f2",
            friendMapId = "FM-2088",
            displayName = "Amira N.",
            username = "@amira_n",
            initials = "AN",
            avatarColor = AccentCyan,
            onlineStatus = OnlineStatus.JUST_NOW,
            friendshipStatus = FriendshipStatus.ACCEPTED,
            isSharingLocation = true,
            lastLocationUpdate = "DEMO • 3 min ago",
            mapXFraction = 0.68f,
            mapYFraction = 0.48f,
            demoAreaLabel = "City Center Plaza (DEMO)",
            isDemo = true
        ),
        DemoFriend(
            id = "f3",
            friendMapId = "FM-3319",
            displayName = "Faridun R.",
            username = "@faridun",
            initials = "FR",
            avatarColor = StatusEmerald,
            onlineStatus = OnlineStatus.RECENT,
            friendshipStatus = FriendshipStatus.ACCEPTED,
            isSharingLocation = false,
            lastLocationUpdate = null,
            mapXFraction = 0.25f,
            mapYFraction = 0.65f,
            demoAreaLabel = "Location Hidden",
            isDemo = true
        ),
        DemoFriend(
            id = "f4",
            friendMapId = "FM-4905",
            displayName = "Madina S.",
            username = "@madina_s",
            initials = "MS",
            avatarColor = StatusAmber,
            onlineStatus = OnlineStatus.OFFLINE,
            friendshipStatus = FriendshipStatus.ACCEPTED,
            isSharingLocation = false,
            lastLocationUpdate = null,
            mapXFraction = 0.72f,
            mapYFraction = 0.25f,
            demoAreaLabel = "Location Hidden",
            isDemo = true
        ),
        DemoFriend(
            id = "f5",
            friendMapId = "FM-5510",
            displayName = "Timur Z.",
            username = "@timur_z",
            initials = "TZ",
            avatarColor = AccentBlue,
            onlineStatus = OnlineStatus.RECENT,
            friendshipStatus = FriendshipStatus.PENDING_INCOMING,
            isSharingLocation = false,
            lastLocationUpdate = null,
            mapXFraction = 0.5f,
            mapYFraction = 0.5f,
            demoAreaLabel = "Pending Approval",
            isDemo = true
        )
    )

    fun initialDemoGroups(): List<DemoGroup> = listOf(
        DemoGroup(
            id = "g1",
            name = "Best Friends",
            description = "Weekend hangouts and coffee meetups",
            memberCount = 5,
            memberInitials = listOf("SS", "SK", "AN", "FR", "MS"),
            inviteCode = "FM-GRP-BEST",
            isOwner = true,
            isDemo = true
        ),
        DemoGroup(
            id = "g2",
            name = "School Friends",
            description = "University campus study & lunch crew",
            memberCount = 8,
            memberInitials = listOf("SS", "FR", "TZ", "AK"),
            inviteCode = "FM-GRP-SCHL",
            isOwner = false,
            isDemo = true
        ),
        DemoGroup(
            id = "g3",
            name = "Football Team",
            description = "Friday evening pitch coordinates & meetups",
            memberCount = 11,
            memberInitials = listOf("SS", "SK", "DR", "KM"),
            inviteCode = "FM-GRP-FOOT",
            isOwner = false,
            isDemo = true
        ),
        DemoGroup(
            id = "g4",
            name = "Travel Group",
            description = "Mountain trip & checkpoint coordination",
            memberCount = 4,
            memberInitials = listOf("SS", "AN", "MS", "SK"),
            inviteCode = "FM-GRP-TRVL",
            isPendingInvite = true,
            isOwner = false,
            isDemo = true
        )
    )

    fun initialDemoMeetups(): List<DemoMeetup> = listOf(
        DemoMeetup(
            id = "m1",
            title = "Friends Meeting",
            description = "Evening coffee & catch-up at the main fountain square.",
            meetingPointName = "Central Fountain Square (DEMO)",
            dateLabel = "Fri, Dec 4",
            timeLabel = "18:30",
            invitedCount = 6,
            isCheckedIn = false,
            rsvpStatus = MeetupRsvp.GOING,
            mapXFraction = 0.52f,
            mapYFraction = 0.44f,
            isDemo = true
        ),
        DemoMeetup(
            id = "m2",
            title = "Weekend Football Match",
            description = "Meet at the North Gate entrance 15 mins before kickoff.",
            meetingPointName = "North Stadium Gate (DEMO)",
            dateLabel = "Sun, Dec 6",
            timeLabel = "16:00",
            invitedCount = 11,
            isCheckedIn = false,
            rsvpStatus = MeetupRsvp.INVITED,
            mapXFraction = 0.28f,
            mapYFraction = 0.28f,
            isDemo = true
        )
    )
}
