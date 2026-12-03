# PR5 Team Report

Team 6: Kolina Katoanga, Yomna Fassatoui, Jordan Baugh, Leo Freije

## 1. Feature Scope

**Feature:** Users can create an account, log in and log out.

**User story:** As a RoadWatch user, I want to create an account and log in and out, so that only signed-in users can report hazards.

**Feature Issue:** [#123](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/issues/123)

**Acceptance criteria:**
1. Registering with a valid username and password saves the account in the database. (Username: 3+ characters. Password: 8 to 20 characters with at least one uppercase letter, one digit and one special character.)
2. Registering with a password that breaks a rule shows the right error message and no account is saved.
3. Logging in with a saved username and the right password logs the user in.
4. Logging in with a wrong password shows an error and the user stays logged out.
5. After logging out, releasing the pin on the map does not open the Hazard Report form and the top button shows "Login" again.
6. On desktop, a saved account is still there after closing and reopening the app.

**In Scope:**
- Registration screen using the password rules in AccountValidator
- Account table in the SQLite database (desktop)
- Login that checks the username and password
- Logout button
- Unit tests for the validator and the account storage

**Out of Scope:**
- Password reset
- Editing or deleting an account
- Linking hazard reports to the account that made them
- Saving accounts on Android and iOS (they only use in-memory storage)
- Email verification or bot protection

## 2. Top Risks
| Risk | CTC | Exposure | Explanation |
|---|---|---|---|
| JB-R1 | Given that there is no email verification or bot protection, then there is concern that the SQLite database will be flooded with accounts from bots with no way to tell the difference between real account and bot accounts. | 2.4 | If the risk were to become an issue, it would be difficult to tell the difference between real and bot account without being able to verify accounts in any way. Deleting accounts too harshly could lead to genuine accounts being delelted, while deleting accounts sparingly could lead to many bot accounts remaining active. Too many bot accounts would degrade the accuracy and usefulness of the app entirely.
| JB-R2 | Given that anyone can submit as many reports as they want, then there is concern that users could spam endless false reports that would confuse other users and overload the database. | 1.6 | If users were to spam an overwhelming number of reports, there would be an immense amount of false information about hazards on the road degrading the accuracy of the app, and also likely causing valid reports to either look suspicious if they've been reported a significant amount of times, or be overlooked due to all the other reports. |
| YF-R3 | Given that login, registration and logout all need the account database and we only have Dec 3 to Dec 10 to build, then there is concern that if the database is late the rest of the feature can't be tested in time. | 1.2 | Since all the rest of the features depend on the database, other features won't be testable and could break during the presentation of our feature, causing our grade to be reduced. |


## 3. Change Control

Any change to the feature after this scope has to be asked for in writing as a GitHub Issue with the label "change request". The person asking for it prices it first: how many days it adds and what it could break or delay. The team then decides together at our next meeting if the answer is yes, no or later. If we say yes, we update the In Scope list, the build plan and the risk register.

## 4. Board Snapshot

![board](screenshots/board.png)

## 5. Build Plan

| Part | Owner | Done by |
|---|---|---|
| Account database | Jordan Baugh | Dec. 7, 2026 |
| Account registration | Leo Freije | Dec. 9, 2026 |
| Login | Kolina Katoanga | Dec. 9, 2026 |
| Logout | Yomna Fassatoui | Dec. 9, 2026 |
