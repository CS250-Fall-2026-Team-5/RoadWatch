package edu.sdsu.cs250.team5.road_watch

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LoginTest {

    // AC-3: Correct saved credentials should log the user in.
    @Test
    fun correctSavedCredentialsLogUserIn() {
        val repository = InMemoryAccountRepository()
        repository.addAccount("testuser", "Password1!")

        val result = SessionUi.login(
            repository,
            "testuser",
            "Password1!"
        )

        assertTrue(result.success)
    }

    // AC-4: A wrong password should keep the user logged out and show an error.
    @Test
    fun wrongPasswordKeepsUserLoggedOut() {
        val repository = InMemoryAccountRepository()
        repository.addAccount("testuser", "Password1!")

        val result = SessionUi.login(
            repository,
            "testuser",
            "WrongPassword1!"
        )

        assertFalse(result.success)
        assertEquals("Incorrect username or password", result.errorMessage)
    }
}
