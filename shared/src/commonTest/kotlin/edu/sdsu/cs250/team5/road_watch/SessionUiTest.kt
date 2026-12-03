package edu.sdsu.cs250.team5.road_watch

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

// All tests check PR5 acceptance criterion 5 => after logging out the Hazard Report form can't be used and the top button shows "Login" again.
class SessionUiTest {

    @Test
    fun buttonShowsLogoutWhenLoggedIn() {
        assertEquals("Logout", SessionUi.topButtonLabel(isLoggedIn = true))
    }

    @Test
    fun buttonShowsLoginAfterLogout() {
        assertEquals("Login", SessionUi.topButtonLabel(isLoggedIn = false))
    }

    @Test
    fun loggedInUserCanSubmitReport() {
        assertTrue(SessionUi.canSubmitReport(isLoggedIn = true))
    }

    @Test
    fun loggedOutUserCannotSubmitReport() {
        assertFalse(SessionUi.canSubmitReport(isLoggedIn = false))
    }
}
