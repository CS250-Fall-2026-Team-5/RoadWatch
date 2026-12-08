# Kolina Katoanga — Team 6

## 1. My Part

I built the login portion of the RoadWatch account feature. I connected the login form to the account repository so saved users are only logged in when their username and password are correct. Incorrect credentials now display an error message and keep the user logged out.

- [Issue #135: Account Creation Slice—Login](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/issues/135)

## 2. My Code

- [Merged PR #142: Add login verification and error handling](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/pull/142)
- [App.kt](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/main/shared/src/commonMain/kotlin/edu/sdsu/cs250/team5/road_watch/App.kt)

The login code uses `accountRepo.verifyAccount(...)` to check the entered username and password. A successful login changes the session state, while an unsuccessful login displays an error message.

## 3. My Tests

### Acceptance Criterion 3

**Logging in with a saved username and the correct password logs the user in.**

- [SessionUiTest.kt](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/main/shared/src/commonTest/kotlin/edu/sdsu/cs250/team5/road_watch/SessionUiTest.kt)

The test creates a saved account and verifies that the correct username and password are accepted.

![Login test before implementation](screenshots/kolina_katoanga_test_before.png)

![Login test after implementation](screenshots/kolina_katoanga_test_after.png)


### Acceptance Criterion 4

**Logging in with an incorrect password shows an error and keeps the user logged out.**

- [SessionUiTest.kt](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/main/shared/src/commonTest/kotlin/edu/sdsu/cs250/team5/road_watch/SessionUiTest.kt)

The test uses a saved account with an incorrect password and verifies that the login attempt is rejected.

![Login test before implementation](screenshots/kolina_katoanga_test_before.png)

![Login test after implementation](screenshots/kolina_katoanga_test_after.png)


## 4. Full Suite

![Full test suite](screenshots/kolina_katoanga_full_suite.png)

I ran the full test suite on the merged `main` branch. The build completed successfully, and no tests were still failing.

## 5. My Risk

### K-R1

The risk was that changing the inherited login code could break the pin, map, or hazard-report workflow. The trigger did not occur because the full test suite passed after the login changes were merged. I kept the login changes limited to credential verification and error handling. Final status: **Closed**.

### K-R2

The risk was that the account-validation rules and database behavior could become inconsistent. The trigger did not occur during testing because the login implementation used the existing account repository and verification behavior without changing the validation rules. Final status: **Closed**.

## 6. AI Disclosure

I used ChatGPT to help understand the existing code and troubleshoot a Kotlin syntax error. I reviewed the suggestions and made the final edits and decisions myself.
