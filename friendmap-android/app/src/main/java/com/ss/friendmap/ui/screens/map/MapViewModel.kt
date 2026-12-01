package com.ss.friendmap.ui.screens.map

import androidx.lifecycle.ViewModel
import com.ss.friendmap.data.models.DemoFriend
import com.ss.friendmap.data.models.DemoMeetup
import com.ss.friendmap.data.models.DemoSharingSession
import com.ss.friendmap.data.models.SharingDuration
import com.ss.friendmap.data.repositories.DemoFriendMapRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MapUiState(
    val zoomLevel: Float = 1.0f,
    val panOffsetX: Float = 0f,
    val panOffsetY: Float = 0f,
    val selectedFriend: DemoFriend? = null,
    val selectedMeetup: DemoMeetup? = null,
    val showConsentPreviewSheet: Boolean = false,
    val demoFriendsOnMap: List<DemoFriend> = DemoFriendMapRepository.initialDemoFriends().filter { it.isSharingLocation },
    val demoMeetupsOnMap: List<DemoMeetup> = DemoFriendMapRepository.initialDemoMeetups(),
    val sharingSession: DemoSharingSession = DemoSharingSession(isActive = false),
    val selectedDuration: SharingDuration = SharingDuration.ONE_HOUR,
    val selectedAudienceLabel: String = "Best Friends (DEMO)"
)

class MapViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    fun zoomIn() {
        _uiState.update { it.copy(zoomLevel = (it.zoomLevel + 0.25f).coerceAtMost(2.2f)) }
    }

    fun zoomOut() {
        _uiState.update { it.copy(zoomLevel = (it.zoomLevel - 0.25f).coerceAtLeast(0.75f)) }
    }

    fun updatePan(dx: Float, dy: Float) {
        _uiState.update {
            it.copy(
                panOffsetX = (it.panOffsetX + dx).coerceIn(-300f, 300f),
                panOffsetY = (it.panOffsetY + dy).coerceIn(-300f, 300f)
            )
        }
    }

    fun centerOnDemoPosition() {
        _uiState.update { it.copy(panOffsetX = 0f, panOffsetY = 0f, zoomLevel = 1.0f) }
    }

    fun selectFriend(friend: DemoFriend?) {
        _uiState.update { it.copy(selectedFriend = friend, selectedMeetup = null) }
    }

    fun selectMeetup(meetup: DemoMeetup?) {
        _uiState.update { it.copy(selectedMeetup = meetup, selectedFriend = null) }
    }

    fun setConsentPreviewOpen(open: Boolean) {
        _uiState.update { it.copy(showConsentPreviewSheet = open) }
    }

    fun selectDuration(duration: SharingDuration) {
        _uiState.update { it.copy(selectedDuration = duration) }
    }

    fun selectAudience(label: String) {
        _uiState.update { it.copy(selectedAudienceLabel = label) }
    }

    fun startDemoSharingPreview() {
        _uiState.update { state ->
            state.copy(
                showConsentPreviewSheet = false,
                sharingSession = DemoSharingSession(
                    isActive = true,
                    duration = state.selectedDuration,
                    audienceSummary = state.selectedAudienceLabel,
                    remainingLabel = "${state.selectedDuration.minutes}m 00s (DEMO)",
                    lastUploadLabel = "DEMO preview active • No real GPS uploaded",
                    isDemo = true
                )
            )
        }
    }

    fun stopSharingImmediately() {
        _uiState.update { state ->
            state.copy(
                sharingSession = DemoSharingSession(
                    isActive = false,
                    lastUploadLabel = "Stopped immediately • Access revoked"
                )
            )
        }
    }
}
