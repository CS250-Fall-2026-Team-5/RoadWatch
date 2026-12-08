# Yomna Fassatoui, Team 6

## 1. My Part

I did the Logout button for our account feature ([Issue #136](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/issues/136)). When you click Logout, all the open boxes close and the fields are cleared. The pin goes back to its box and the button says "Login" again. Once you are logged out you can't submit a report anymore.

## 2. My Code

- [PR #140: Add Logout button and block reports when logged out](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/pull/140)

## 3. My Tests

My tests are in [SessionUiTest.kt](../../shared/src/commonTest/kotlin/edu/sdsu/cs250/team5/road_watch/SessionUiTest.kt). They all check AC 5 from PR5: after logging out, the pin doesn't open the report form and the button shows "Login" again.

- buttonShowsLoginAfterLogout: the button says "Login" after you log out
- buttonShowsLogoutWhenLoggedIn: the button says "Logout" while you are logged in
- loggedOutUserCannotSubmitReport: you can't submit a report after logging out
- loggedInUserCanSubmitReport: you can still submit a report when logged in

Before my code the tests fail:

![before](screenshots/yomna_fassatoui_test_before.png)

After my code they pass:

![after](screenshots/yomna_fassatoui_test_after.png)

## 4. Full Suite

I ran all the tests on main after everyone merged. 42 tests and 0 failures.

![full suite](screenshots/yomna_fassatoui_full_suite.png)

Tests still failing:
- None

## 5. My Risk

**Risk ID:** YF-R3 (waiting on the account database)

**Did the trigger fire?** Yes. The database PR (#141) was merged on Dec 6, so it wasn't open by Dec 5.

**What happened:** It didn't slow the team down. While the database was being built we kept working on our own parts. Logout doesn't need the database so I merged it on Dec 6. Once the database was in, login and registration were connected to it and merged on Dec 7. The whole feature was tested before the deadline and all 42 tests pass on main.

**Final status:** Closed

## 6. AI Disclosure

I used AI to help me format this file in Markdown.
