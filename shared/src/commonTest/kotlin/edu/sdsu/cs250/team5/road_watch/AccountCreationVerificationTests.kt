package edu.sdsu.cs250.team5.road_watch

import kotlin.test.Test
import kotlin.test.assertEquals

class AccountCreationVerificationTests {

    //JB-02
    @Test
    fun usernameMustContain3CharactersTest() {
        assertEquals("Username must contain 3 or more characters", AccountValidator.validate("", "P4ssword!"))
    }

    //JB-03
    @Test
    fun passwordRequirementsTest() {
        assertEquals("Password length must be between 8 to 20 characters", AccountValidator.validate("admin", "P4ss"))
        assertEquals("Password must contain a special character", AccountValidator.validate("admin", "Password"))
        assertEquals("Password must contain an uppercase letter", AccountValidator.validate("admin", "password$"))
        assertEquals("Password must contain at least one digit", AccountValidator.validate("admin", "Password$"))
    }

    //JB-04
    @Test
    fun accountCreationTest() {
        assertEquals(null, AccountValidator.validate("admin", "P4ssword!"))
    }
}
