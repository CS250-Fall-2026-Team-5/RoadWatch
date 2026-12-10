# Jordan Baugh — Team 6

## 1. My Part

I built the database for the RoadWatch account feature. This included created a sqlite table to store the usernames and hashed passwords of each accounts as well as creating functions to add accounts to the database, check if an account is in the database, and check if their passwords match the passwords in the databse.

- [Issue #133: Account Creation Slice: Account database](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/issues/135)

## 2. My Code

- [Merged PR #141: Database Updates](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/pull/141)

Note: I accidentally put my "Fixes #133" in one of my merges rather than my PR and thought it'd do the same thing, but now unfortunately the Issue doesn't link to the PR.

## 3. My Tests

### Acceptance Criterion 1

**Registering with a valid username and password saves the account in the database.**

- [DatabaseTests.kt](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/main/shared/src/commonTest/kotlin/edu/sdsu/cs250/team5/road_watch/DatabaseTests.kt)

The test creates a saved account and makes sure that the account exists in the database.

![Before Correct Implementation](screenshots/jordan_baugh_test_before.png)

![After Correct Implementation](screenshots/jordan_baugh_test_after.png)

### Acceptance Criterion 6

**On desktop, a saved account is still there after closing and reopening the app.**

- [DatabaseTests.kt](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/main/shared/src/commonTest/kotlin/edu/sdsu/cs250/team5/road_watch/DatabaseTests.kt)

The test creates a saved account specifically using a temporary SqliteAccountRepository, and ensure that the account exists in the database.

![Before Correct Implementation](screenshots/jordan_baugh_test_before.png)

![After Correct Implementation](screenshots/jordan_baugh_test_after.png)


## 4. Full Suite

![Full test suite](screenshots/jordan_baugh_full_suite.png)


## 5. My Risk

### JB-R1

Given that there is no email verification or bot protection, then there is concern that the SQLite database will be flooded with accounts from bots with no way to tell the difference between real account and bot accounts. The measures that would protect against this threat are out of scope, and this would only occur during actual production with a live database, therefore protections have not been implemented. Status: Open.

### JB-R2

Given that anyone can submit as many reports as they want, then there is concern that users could spam endless false reports that would confuse other users and overload the database. This is still possible, but given that Hazard Reports and barely implemented and don't function properly yet, it was decided that this was not a priority. Status: Open.

## 6. AI Disclosure

I asked ChatGPT to explain how to create a temporary database for testing.
