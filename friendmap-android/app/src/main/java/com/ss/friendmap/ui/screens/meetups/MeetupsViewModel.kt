package com.ss.friendmap.ui.screens.meetups

import androidx.lifecycle.ViewModel
import com.ss.friendmap.data.models.DemoMeetup
import com.ss.friendmap.data.models.MeetupRsvp
import com.ss.friendmap.data.repositories.DemoFriendMapRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

data class MeetupsUiState(
    val meetups: List<DemoMeetup> = DemoFriendMapRepository.initialDemoMeetups(),
    val showCreateDialog: Boolean = false,
    val feedbackMessage: String? = null
)

class MeetupsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MeetupsUiState())
    val uiState: StateFlow<MeetupsUiState> = _uiState.asStateFlow()

    fun setCreateDialogOpen(open: Boolean) {
        _uiState.update { it.copy(showCreateDialog = open) }
    }

    fun toggleCheckIn(meetupId: String) {
        _uiState.update { state ->
            state.copy(
                meetups = state.meetups.map { meetup ->
                    if (meetup.id == meetupId) {
                        val nextChecked = !meetup.isCheckedIn
                        meetup.copy(
                            isCheckedIn = nextChecked,
                            rsvpStatus = if (nextChecked) MeetupRsvp.GOING else meetup.rsvpStatus
                        )
                    } else meetup
                },
                feedbackMessage = "DEMO check-in updated. Checking in never reveals your live GPS location."
            )
        }
    }

    fun updateRsvp(meetupId: String, rsvp: MeetupRsvp) {
        _uiState.update { state ->
            state.copy(
                meetups = state.meetups.map {
                    if (it.id == meetupId) it.copy(rsvpStatus = rsvp) else it
                }
            )
        }
    }

    fun createDemoMeetup(title: String, pointName: String, dateLabel: String, timeLabel: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) return
        val newMeetup = DemoMeetup(
            id = "m-${UUID.randomUUID().toString().take(6)}",
            title = cleanTitle,
            description = "Organized via FriendMap Meetup Mode (DEMO).",
            meetingPointName = pointName.trim().ifEmpty { "Selected Map Point (DEMO)" },
            dateLabel = dateLabel.trim().ifEmpty { "Sat, Dec 12" },
            timeLabel = timeLabel.trim().ifEmpty { "17:00" },
            invitedCount = 3,
            rsvpStatus = MeetupRsvp.GOING,
            mapXFraction = 0.45f,
            mapYFraction = 0.55f,
            isDemo = true
        )
        _uiState.update {
            it.copy(
                meetups = listOf(newMeetup) + it.meetups,
                showCreateDialog = false,
                feedbackMessage = "Created DEMO meetup \"$cleanTitle\" without sharing live GPS."
            )
        }
    }

    fun clearFeedback() {
        _uiState.update { it.copy(feedbackMessage = null) }
    }
}
