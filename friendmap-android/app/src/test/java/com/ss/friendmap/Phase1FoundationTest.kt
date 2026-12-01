package com.ss.friendmap

import com.ss.friendmap.app.AppInfo
import com.ss.friendmap.data.models.DemoSharingSession
import com.ss.friendmap.data.repositories.DemoFriendMapRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Phase1FoundationTest {

    @Test
    fun officialBranding_preservesSSCredits() {
        assertEquals("FriendMap", AppInfo.APP_NAME)
        assertEquals("S&S", AppInfo.DEVELOPER_BRAND)
        assertTrue(AppInfo.OFFICIAL_CREDIT.contains("SAYOD AND SUBHON"))
    }

    @Test
    fun defaultSharingSession_isDisabledByDefault() {
        val session = DemoSharingSession()
        assertFalse(session.isActive)
    }

    @Test
    fun demoRepository_marksAllDemoItemsExplicitly() {
        assertTrue(DemoFriendMapRepository.currentUserDemoProfile.isDemo)
        assertTrue(DemoFriendMapRepository.initialDemoFriends().all { it.isDemo })
        assertTrue(DemoFriendMapRepository.initialDemoGroups().all { it.isDemo })
        assertTrue(DemoFriendMapRepository.initialDemoMeetups().all { it.isDemo })
    }
}
