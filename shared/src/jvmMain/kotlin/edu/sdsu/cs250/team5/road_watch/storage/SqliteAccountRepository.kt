package edu.sdsu.cs250.team5.road_watch.storage

// HazardReport = the data model we store/return. AccountRepository = the interface we implement.
import edu.sdsu.cs250.team5.road_watch.Account
import edu.sdsu.cs250.team5.road_watch.AccountRepository
import edu.sdsu.cs250.team5.road_watch.AccountValidator

// java.sql = JDBC, the standard Java/JVM API for talking to databases.
// This is why this class is JVM-only (Android/iOS don't have java.sql).
import java.sql.DriverManager   // opens a connection to the database
import java.sql.ResultSet       // the "cursor" we read query results from


/**
 * Stores and retrieves hazard reports using SQLite.
 */
class SqliteAccountRepository(

    // The database location. Defaults to a local file "roadwatch.db".
    // It's a constructor PARAMETER (not hardcoded) so tests can pass in a
    // throwaway temp database instead of hitting the real one.
    private val databaseUrl: String = "jdbc:sqlite:roadwatch.db"

) : AccountRepository() {


    // The table name, stored in one place. The SQL statements below interpolate
    // this ($tableName). It's a fixed internal constant — never user input — so
    // putting it in the SQL string is safe (unlike user values, which use ?).
    private val tableName = "accounts"


    /**
     * Validates and stores a report, then returns its database-assigned ID.
     * The description, type, and coordinates are stored unchanged.
     *
     * @throws IllegalArgumentException if the description is blank or
     * the coordinates are outside their valid ranges.
     */
    override fun addAccount(
        username: String,
        password: String
    ): Account {

        // ───────────────────────────────────────────────────────────
        // STEP 1 — VALIDATE FIRST (guard clauses)
        // Reject bad input up front, before we open the DB or write anything.
        // require(...) throws IllegalArgumentException if the condition is false.
        // ───────────────────────────────────────────────────────────

        val validationError = AccountValidator.validate(
            username = username,
            password = password
        )

        require(validationError == null) {
            validationError ?: "Account invalid"
        }

        val hashedPassword = hashPassword(password)


        // ───────────────────────────────────────────────────────────
        // STEP 2 — OPEN A CONNECTION
        // getConnection opens a line to the .db file.
        // .use { } runs the block, then GUARANTEES the connection is closed
        // afterward — even if something throws. (Kotlin's version of RAII,
        // since the JVM has no destructors.) 'return' hands back whatever
        // the .use block produces at the end (the HazardReport in STEP 5).
        // ───────────────────────────────────────────────────────────
        return DriverManager.getConnection(databaseUrl).use { connection ->


            // ───────────────────────────────────────────────────────
            // STEP 3 — INSERT THE ROW (safely)
            // prepareStatement builds the INSERT with ? placeholders instead
            // of gluing the values into the SQL text. This is what prevents
            // SQL injection: the values are sent separately and treated as
            // pure data, never as SQL commands.
            // ($tableName is safe here — it's our own constant, not user input.)
            // ───────────────────────────────────────────────────────
            connection.prepareStatement(
                """
                INSERT INTO $tableName (username, password)
                VALUES (?, ?)
                """.trimIndent()
            ).use { statement ->   // .use closes the statement too

                // Fill each ? placeholder, in order (1-based):
                statement.setString(1, username)  
                statement.setString(2, hashedPassword)

                // Actually run the write. executeUpdate is for INSERT/UPDATE/DELETE.
                statement.executeUpdate()
            }


            // ───────────────────────────────────────────────────────
            // STEP 4 — READ BACK THE GENERATED ID
            // We never set the id — the table's AUTOINCREMENT column makes SQLite
            // assign it. last_insert_rowid() asks SQLite what id it just handed out.
            // It MUST be on the SAME connection as the insert, because that value
            // is tracked per-connection.
            // ───────────────────────────────────────────────────────
            val id = connection.createStatement().use { statement ->
                statement.executeQuery("SELECT last_insert_rowid()").use { result ->

                    // result is a cursor; .next() steps onto the single row it returned.
                    // check(...) throws if there somehow isn't one (shouldn't happen).
                    check(result.next()) {
                        "Could not read the new report ID"
                    }

                    // Read column 1 of that row = the new id.
                    result.getLong(1)
                }
            }


            // ───────────────────────────────────────────────────────
            // STEP 5 — RETURN THE FINISHED REPORT
            // Hand back a HazardReport carrying the real id SQLite assigned,
            // plus the values we just stored. This is the .use block's result,
            // so it's what 'return' (STEP 2) gives back to the caller.
            // ───────────────────────────────────────────────────────
            Account(
                id = id,
                username = username,
                password = hashedPassword
            )
        }
    }

    protected override fun getAccount(username: String): Account? {

        return DriverManager.getConnection(databaseUrl).use { connection ->

            // Parameterized SELECT — the id is user input, so it goes through a ?.
            connection.prepareStatement("SELECT * FROM $tableName WHERE username = ?").use { statement ->

                // Bind the id into placeholder 1.
                statement.setString(1, username)

                statement.executeQuery().use { result ->

                    // If there's a matching row, map it; otherwise return null.
                    // The '?' return type forces callers to handle the "not found" case.
                    if (result.next()) {
                        result.toAccount()
                    } else {
                        null
                    }
                }
            }
        }
    }

    /**
     * Converts the current database row into the shared report model.
     * The result cursor must already point to a row.
     *
     * This is an EXTENSION function on ResultSet (note "ResultSet.toHazardReport").
     * Writing it once here means both getAllReports and getReport reuse the same
     * row-to-object mapping (DRY) — one place to write it, one place to change it.
     */
    private fun ResultSet.toAccount(): Account {
        return Account (

            // Read each column out of the current row, BY NAME:
            id = getLong("id"),
            username = getString("username"),
            password = getString("password")
        )
    }
}