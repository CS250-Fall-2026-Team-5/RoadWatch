# Yomna Fassatoui

## PR5 Individual Risk Assessment

The team feature is user account creation, login, and logout. I will be responsible for the logout part, including resetting the app back to its logged-out state.

---

## Risk YF-R1: A logged-out user can still report

- **CTC statement:** Given that the inherited login only sets isLoggedIn to true and nothing else checks who is logged in, then there is concern that a Hazard Report box that was already open stays usable after logout and a logged-out user can still submit a report.
- **Category:** Technical (inherited code)
- **Probability:** 0.5
- **Impact:** 3 - Marginal
- **Cost:** 2 days
- **Exposure:** 1.0
- **Owner:** Yomna Fassatoui
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** When the user clicks Logout, close every open box and clear the username and password. Also put the pin back in its box and write a test for it.
- **Monitoring:** Trigger = after clicking Logout a box is still open or Submit Report still works.
- **Management:** If it happens, add a check for isLoggedIn right in the Submit Report button so a logged-out user can never save a report.

---

## Risk YF-R2: Everyone editing App.kt

- **CTC statement:** Given that login, registration and logout are all in App.kt and the 4 of us will change it the same week, then there is concern that our pull requests will conflict and a merge will break someone else's part.
- **Category:** Technical
- **Probability:** 0.7
- **Impact:** 3 - Marginal
- **Cost:** 1 day
- **Exposure:** 0.7
- **Owner:** Yomna Fassatoui
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** Before changing App.kt, each of us says in the group chat which part we are touching, pulls main first and keeps the PR small.
- **Monitoring:** Trigger = a pull request shows a merge conflict in App.kt, or the tests fail after a merge to main.
- **Management:** If it happens, merge main into the branch, keep both changes when fixing the conflict, and run the tests again before merging.

---

## Risk YF-R3: Waiting on the account database

- **CTC statement:** Given that login, registration and logout all need the account database and we only have Dec 3 to Dec 10 to build right before finals, then there is concern that if the database is late the rest of the feature can't be tested before Dec 10.
- **Category:** Project (people risk)
- **Probability:** 0.4
- **Impact:** 2 - Critical
- **Cost:** 3 days
- **Exposure:** 1.2
- **Owner:** Yomna Fassatoui
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** The account database is the first part we build, with a goal of having its PR open by Dec 5. Until then, the rest of us test our parts with the in-memory storage the app already uses, so nobody is stuck waiting.
- **Monitoring:** Trigger = the account database PR is not open by Dec 5.
- **Management:** If it happens, we bring it up at the next team meeting and someone helps with the database. If it still isn't ready by Dec 8, we demo login, registration and logout with in-memory accounts and list the database as unfinished.

---

## AI Disclosure

I used AI to help me format this file in Markdown.
