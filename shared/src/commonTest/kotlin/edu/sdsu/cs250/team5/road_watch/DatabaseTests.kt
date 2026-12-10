package edu.sdsu.cs250.team5.road_watch

import edu.sdsu.cs250.team5.road_watch.storage.SqliteAccountRepository
import edu.sdsu.cs250.team5.road_watch.storage.initializeDatabase
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue
import kotlin.test.assertFailsWith
import java.nio.file.Files



class DatabaseTests {

    // Registering with a valid username and password saves the account in the database.
    @Test
    fun databaseSavesAccountCorrectly() {
        val testUsername = "test123"
        val testPassword = "P4ssword!"

        val testAccountRepo = InMemoryAccountRepository()

        testAccountRepo.addAccount(testUsername, testPassword)

        val testAccount = testAccountRepo.getAccount(testUsername)

        assertNotEquals(testAccount, null)
        if(testAccount != null)
        {
            assertEquals(testAccount.username, testUsername)
            assertTrue(testAccountRepo.verifyPassword(testPassword, testAccount.password))
        }
    }

    @Test
    fun desktopDatabaseSavesAccountCorrectly() {
        val testUsername = "test123"
        val testPassword = "P4ssword!"

        val tempDatabase = Files.createTempFile("roadwatch-test", ".db")
        try {
            initializeDatabase(
            databaseUrl = "jdbc:sqlite:${tempDatabase.toAbsolutePath()}"
            )
            val testAccountRepo = SqliteAccountRepository(
                databaseUrl = "jdbc:sqlite:${tempDatabase.toAbsolutePath()}"
            )

            testAccountRepo.addAccount(testUsername, testPassword)

            val testAccount = testAccountRepo.getAccount(testUsername)
    
            assertNotEquals(testAccount, null)
            if(testAccount != null)
            {
                assertEquals(testAccount.username, testUsername)
                assertTrue(testAccountRepo.verifyPassword(testPassword, testAccount.password))
            }
        } finally {
            Files.deleteIfExists(tempDatabase)
        }
        
    }
}
