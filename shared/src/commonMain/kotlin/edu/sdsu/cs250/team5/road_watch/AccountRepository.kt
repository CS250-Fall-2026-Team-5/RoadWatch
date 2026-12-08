package edu.sdsu.cs250.team5.road_watch

// Used for hashing passwords
import at.favre.lib.crypto.bcrypt.BCrypt

abstract class AccountRepository {

    abstract fun addAccount(
        username: String,
        password: String
    ): Account

    fun verifyAccount(username: String, password: String): Boolean {
        var acc = getAccount(username)
        if(acc == null)
        {
            return false
        }
        var result = verifyPassword(password, acc.password)
        return result
    }

    protected abstract fun getAccount(username: String): Account?

    fun hashPassword(password: String): String { return BCrypt.withDefaults().hashToString(12, password.toCharArray()) }

    fun verifyPassword(password: String, storedHash: String): Boolean {
        val result = BCrypt.verifyer().verify(password.toCharArray(), storedHash)
        return result.verified
    }
}

class InMemoryAccountRepository : AccountRepository() {

    private val accounts = mutableListOf<Account>()

    private var nextId = 1L

    override fun addAccount(
        username: String,
        password: String
    ): Account {

        val validationError = AccountValidator.validate(
            username = username,
            password = password
        )

        require(validationError == null) {
            validationError ?: "Account invalid"
        }

        val hashedPassword = hashPassword(password)

        val account = Account (
            id = nextId++,
            username = username,
            password = hashedPassword
        )

        accounts.add(account)

        return account
    }

    

    protected override fun getAccount(username: String): Account? {
        return accounts.firstOrNull { it.username == username }
    }
}