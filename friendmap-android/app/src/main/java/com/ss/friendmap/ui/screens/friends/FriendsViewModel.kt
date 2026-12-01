package com.ss.friendmap.ui.screens.friends

import androidx.lifecycle.ViewModel
import com.ss.friendmap.data.models.DemoFriend
import com.ss.friendmap.data.models.FriendshipStatus
import com.ss.friendmap.data.repositories.DemoFriendMapRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class FriendsFilter(val label: String) {
    ALL("All Friends"),
    SHARING("Sharing (DEMO)"),
    PENDING("Requests")
}

data class FriendsUiState(
    val searchQuery: String = "",
    val selectedFilter: FriendsFilter = FriendsFilter.ALL,
    val friends: List<DemoFriend> = DemoFriendMapRepository.initialDemoFriends(),
    val showAddFriendSheet: Boolean = false,
    val statusBannerMessage: String? = null
) {
    val visibleFriends: List<DemoFriend>
        get() {
            val query = searchQuery.trim().lowercase()
            return friends.filter { friend ->
                val matchesFilter = when (selectedFilter) {
                    FriendsFilter.ALL -> friend.friendshipStatus == FriendshipStatus.ACCEPTED
                    FriendsFilter.SHARING -> friend.friendshipStatus == FriendshipStatus.ACCEPTED && friend.isSharingLocation
                    FriendsFilter.PENDING -> friend.friendshipStatus != FriendshipStatus.ACCEPTED
                }
                val matchesQuery = query.isEmpty() ||
                    friend.displayName.lowercase().contains(query) ||
                    friend.username.lowercase().contains(query) ||
                    friend.friendMapId.lowercase().contains(query)
                matchesFilter && matchesQuery
            }
        }

    val pendingCount: Int
        get() = friends.count { it.friendshipStatus != FriendshipStatus.ACCEPTED }
}

class FriendsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FriendsUiState())
    val uiState: StateFlow<FriendsUiState> = _uiState.asStateFlow()

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectFilter(filter: FriendsFilter) {
        _uiState.update { it.copy(selectedFilter = filter) }
    }

    fun setAddFriendSheetOpen(open: Boolean) {
        _uiState.update { it.copy(showAddFriendSheet = open) }
    }

    fun acceptPendingFriend(friendId: String) {
        _uiState.update { state ->
            state.copy(
                friends = state.friends.map {
                    if (it.id == friendId) {
                        it.copy(
                            friendshipStatus = FriendshipStatus.ACCEPTED,
                            demoAreaLabel = "Location Hidden"
                        )
                    } else it
                },
                statusBannerMessage = "Accepted DEMO friend request. Location remains hidden until explicitly shared."
            )
        }
    }

    fun rejectPendingFriend(friendId: String) {
        _uiState.update { state ->
            state.copy(
                friends = state.friends.filterNot { it.id == friendId },
                statusBannerMessage = "Declined DEMO friend request."
            )
        }
    }

    fun clearStatusMessage() {
        _uiState.update { it.copy(statusBannerMessage = null) }
    }
}
