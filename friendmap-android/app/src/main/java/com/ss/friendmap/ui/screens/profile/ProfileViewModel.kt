package com.ss.friendmap.ui.screens.profile

import androidx.lifecycle.ViewModel
import com.ss.friendmap.data.models.UserProfile
import com.ss.friendmap.data.repositories.DemoFriendMapRepository
import com.ss.friendmap.localization.AppLanguage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ProfileUiState(
    val profile: UserProfile = DemoFriendMapRepository.currentUserDemoProfile,
    val selectedLanguage: AppLanguage = AppLanguage.ENGLISH,
    val showSettingsSheet: Boolean = false,
    val showAboutDialog: Boolean = false,
    val showQrFullscreen: Boolean = false,
    val notificationsEnabledPreview: Boolean = true,
    val feedbackMessage: String? = null
)

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun setLanguage(language: AppLanguage) {
        _uiState.update {
            it.copy(
                selectedLanguage = language,
                feedbackMessage = "Language switched to ${language.nativeName}"
            )
        }
    }

    fun setSettingsSheetOpen(open: Boolean) {
        _uiState.update { it.copy(showSettingsSheet = open) }
    }

    fun setAboutDialogOpen(open: Boolean) {
        _uiState.update { it.copy(showAboutDialog = open) }
    }

    fun setQrFullscreen(open: Boolean) {
        _uiState.update { it.copy(showQrFullscreen = open) }
    }

    fun toggleNotificationsPreview() {
        _uiState.update { it.copy(notificationsEnabledPreview = !it.notificationsEnabledPreview) }
    }

    fun showFeedback(message: String) {
        _uiState.update { it.copy(feedbackMessage = message) }
    }

    fun clearFeedback() {
        _uiState.update { it.copy(feedbackMessage = null) }
    }
}
