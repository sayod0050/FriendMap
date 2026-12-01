package com.ss.friendmap.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ss.friendmap.localization.FriendMapStrings
import com.ss.friendmap.ui.theme.AccentBlue
import com.ss.friendmap.ui.theme.AccentBlueBright
import com.ss.friendmap.ui.theme.NavyBorder
import com.ss.friendmap.ui.theme.NavyDeep
import com.ss.friendmap.ui.theme.NavySurface
import com.ss.friendmap.ui.theme.TextMuted

@Composable
fun FriendMapBottomBar(
    currentRoute: String?,
    strings: FriendMapStrings,
    onSelectTab: (MainTab) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(NavyDeep)
            .navigationBarsPadding()
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        NavigationBar(
            containerColor = NavySurface,
            tonalElevation = 0.dp,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .border(1.dp, NavyBorder, RoundedCornerShape(22.dp))
        ) {
            MainTab.entries.forEach { tab ->
                val selected = currentRoute == tab.route
                NavigationBarItem(
                    selected = selected,
                    onClick = { onSelectTab(tab) },
                    icon = {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = tab.label(strings)
                        )
                    },
                    label = {
                        Text(
                            text = tab.label(strings),
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = AccentBlueBright,
                        selectedTextColor = AccentBlueBright,
                        indicatorColor = AccentBlue.copy(alpha = 0.18f),
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted
                    )
                )
            }
        }
    }
}
