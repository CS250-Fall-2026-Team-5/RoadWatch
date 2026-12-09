# Leo Freije - Team 6

## 1. My Part
I built a registration form that lets users create an account. It includes username, password, and confirm password fields, plus a close “X” button to close the form without submitting. 
**Issue: [link](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/issues/134)**

---

## 2. My Code
**PR: [link](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/pull/145)**

---

## 3. My Tests
**Test file: [link](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/leo-f/shared/src/commonTest/kotlin/edu/sdsu/cs250/team5/road_watch/AccountRegistrationTest.kt)**

- **Test 1: acceptsValidCredentialsAndSavesAccount()**
"Registering with a valid username and password saves the account in the database. (Username: 3+ characters. Password: 8 to 20 characters with at least one uppercase letter, one digit and one special character.)"
Checks that a valid username and password are accepted and saved, meaning that the username is at least 3 characters and the password is between 8 to 20 characters, containing at least one digit, special character, and capital letter.

- **Test 2: rejectsPasswordWithoutUppercaseLetter()**
"Registering with a password that breaks a rule shows the right error message and no account is saved."
Checks that a password missing a capital letter is rejected and not saved within the database, with the correct error message “Password must contain an uppercase letter” displayed.

Before:
![before](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/leo-f/docs/FINAL/screenshots/leo_freije_test_before.png)

After:
![after](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/leo-f/docs/FINAL/screenshots/leo_freije_test_after.png)

---

## 4. Full Suite
I ran the full suite on main after merging my code from leof. I opened another PR to fix the failing tests resulting from name changes before any teammates ran the full suite.
42 tests. 40 passed, 2 failed.

![full suite](https://github.com/CS250-Fall-2026-Team-5/RoadWatch/blob/leo-f/docs/FINAL/screenshots/leo_freije_full_suite.png)

**Failing tests:**
- AccountCreationVerificationTests[jvm] > usernameMustContain3CharactersTest[jvm] FAILED: 
Failed because I changed the error message, but the original test expected the original error message for a username containing at least 3 characters.
- AccountCreationVerificationTests[jvm] > passwordRequirementsTest[jvm] FAILED:
Failed because I changed the error message, but the original test expected the original error message for a password containing at least one digit.

---

## 5. My Risk
- **Risk ID:** LF-R1
- **Trigger:** The trigger did not fire. The registration form now displays a specific error message when a password fails a required rule, so the user can tell which requirement needs to be resolved.
- **What I did:** I added password validation for the 8 to 20 character requirement and at least one uppercase letter, digit, and special character. I also added a confirm password field to make it more difficult for users to accidentally mistype their passwords. I updated the registration UI so the validation errors are actually displayed to the user.
- **Final status:** Closed

- **Risk ID:** LF-R2
- **Trigger:** The trigger was not activated during my testing, but the possibility of duplicate usernames still exists because username uniqueness has not been fully enforced or verified.
- **What I did:** I monitored the registration and account storage behavior while testing account creation. Since duplicate username handling was not part of my registration implementation and has not been confirmed to be prevented by the database, I left this risk open for continued monitoring.
- **Final status:** Watching

---

## AI Disclosure
ChatGPT helped me learn the syntax of multiple androidx Compose library features, such as visualTransformation and IconButton.

