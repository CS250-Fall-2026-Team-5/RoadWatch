# Leo Freije

## PR5 Individual Risk Assessment

The team feature is user account creation, login, and logout. I will be working on account registration, including the registration screen, username and password validation, and displaying error messages for invalid registration attempts.

---

## Risk LF-R1: Password rules make registration difficult

- **CTC statement:** Given that account registration requires a password between 8 and 20 characters with at least one uppercase letter, one digit, and one special character, there is concern that users may fail registration if the password rules are not clearly shown or explained.
- **Category:** Business
- **Probability:** 0.5
- **Impact:** 3 - Marginal
- **Cost:** 1 days
- **Exposure:** 0.5
- **Owner:** Leo Freije
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** Display the password requirements on the registration screen and return a specific error message when a password violates a rule.
- **Monitoring:** Watch for registration tests where an invalid password is rejected without the correct error message or where users cannot tell which password rule failed.
- **Management:** If the risk occurs, update the registration form and error messages so each password requirement is clear to users, then rerun the registration tests.

---

## Risk LF-R2: Duplicate usernames are accepted

- **CTC statement:** Given that each account may have its own database ID but username uniqueness is not specified, there is concern that multiple accounts could be created with the same username, making login ambiguous.
- **Category:** Techincal
- **Probability:** 0.4
- **Impact:** 2 - Critical
- **Cost:** 2
- **Exposure:** 0.8
- **Owner:** Leo Freije
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** Check whether a username already exists in the database before saving a new account and add a test that attempts to create the same username twice.
- **Monitoring:** Watch the database for a test where a duplicate username in a registration succeeds.
- **Management:** If duplicate usernames are accepted, prevent registration when the username already exists, display an error message, and rerun tests.

---

## AI Disclosure
I used ChatGPT to create a template format for my response.


