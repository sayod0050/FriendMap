package com.ss.friendmap.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.ss.friendmap.localization.FriendMapStrings

object FriendMapRoutes {
    const val SPLASH = "splash"
    const val WELCOME = "welcome"
    const val MAIN = "main"
}

enum class MainTab(
    val route: String,
    val icon: ImageVector
) {
    MAP("tab_map", Icons.Rounded.Map),
    FRIENDS("tab_friends", Icons.Rounded.People),
    GROUPS("tab_groups", Icons.Rounded.Groups),
    MEETUPS("tab_meetups", Icons.Rounded.Event),
    PROFILE("tab_profile", Icons.Rounded.Person);

    fun label(strings: FriendMapStrings): String = when (this) {
        MAP -> strings.navMap
        FRIENDS -> strings.navFriends
        GROUPS -> strings.navGroups
        MEETUPS -> strings.navMeetups
        PROFILE -> strings.navProfile
    }
}
