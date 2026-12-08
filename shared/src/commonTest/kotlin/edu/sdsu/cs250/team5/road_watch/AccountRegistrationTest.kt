package edu.sdsu.cs250.team5.road_watch

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith

class AccountRegistrationTest {
    @Test
    fun acceptsValidCredentialsAndSavesAccount() {
        val repo = InMemoryAccountRepository()
        val account = repo.addAccount(username = "validTest", password = "passwOrd4$")

        assertEquals("validTest", account.username)
        assertNotEquals("Password4!", account.password)

        assertTrue(repo.verifyAccount(username = "validTest", password = "passwOrd4$"))
    }

    @Test
    fun rejectsPasswordWithoutUppercaseLetter() {
        val repo = InMemoryAccountRepository()
        val exception = assertFailsWith<IllegalArgumentException> {
            repo.addAccount(username = "invalidTest", password = "password4$")
        }

        assertEquals("Password must contain an uppercase letter", exception.message)

        assertFalse(repo.verifyAccount(username = "invalidTest", password = "password4$"))
    }
}
