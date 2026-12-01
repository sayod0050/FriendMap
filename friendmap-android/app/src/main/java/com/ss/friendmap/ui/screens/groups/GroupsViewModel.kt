package com.ss.friendmap.ui.screens.groups

import androidx.lifecycle.ViewModel
import com.ss.friendmap.data.models.DemoGroup
import com.ss.friendmap.data.repositories.DemoFriendMapRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

data class GroupsUiState(
    val groups: List<DemoGroup> = DemoFriendMapRepository.initialDemoGroups(),
    val selectedGroup: DemoGroup? = null,
    val showCreateDialog: Boolean = false,
    val feedbackMessage: String? = null
)

class GroupsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GroupsUiState())
    val uiState: StateFlow<GroupsUiState> = _uiState.asStateFlow()

    fun selectGroup(group: DemoGroup?) {
        _uiState.update { it.copy(selectedGroup = group) }
    }

    fun setCreateDialogOpen(open: Boolean) {
        _uiState.update { it.copy(showCreateDialog = open) }
    }

    fun createDemoGroup(name: String, description: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        val newGroup = DemoGroup(
            id = "g-${UUID.randomUUID().toString().take(6)}",
            name = cleanName,
            description = description.trim().ifEmpty { "Private friend group (DEMO)" },
            memberCount = 1,
            memberInitials = listOf("SS"),
            inviteCode = "FM-GRP-${(1000..9999).random()}",
            isOwner = true,
            isDemo = true
        )
        _uiState.update {
            it.copy(
                groups = listOf(newGroup) + it.groups,
                showCreateDialog = false,
                feedbackMessage = "Created DEMO group \"$cleanName\". Location sharing remains OFF."
            )
        }
    }

    fun acceptGroupInvite(groupId: String) {
        _uiState.update { state ->
            state.copy(
                groups = state.groups.map {
                    if (it.id == groupId) it.copy(isPendingInvite = false) else it
                },
                feedbackMessage = "Joined DEMO group. Location sharing is not auto-activated."
            )
        }
    }

    fun declineOrLeaveGroup(groupId: String) {
        _uiState.update { state ->
            state.copy(
                groups = state.groups.filterNot { it.id == groupId },
                selectedGroup = null,
                feedbackMessage = "Removed DEMO group from your list."
            )
        }
    }

    fun clearFeedback() {
        _uiState.update { it.copy(feedbackMessage = null) }
    }
}
