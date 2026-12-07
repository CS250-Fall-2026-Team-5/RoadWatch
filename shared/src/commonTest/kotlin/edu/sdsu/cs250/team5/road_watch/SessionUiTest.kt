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
    // AC-3: Logging in with a saved username and the right password logs the user in.
    @Test
    fun savedUsernameAndCorrectPasswordAreAccepted() {
        val repository = InMemoryAccountRepository()
        repository.addAccount("testuser", "Password1!")

        assertTrue(
            repository.verifyAccount("testuser", "Password1!")
        )
    }

    // AC-4: Logging in with a wrong password shows an error and the user stays logged out.
    @Test
    fun wrongPasswordIsRejected() {
        val repository = InMemoryAccountRepository()
        repository.addAccount("testuser", "Password1!")

        assertFalse(
            repository.verifyAccount("testuser", "WrongPassword1!")
        )
    }
}
