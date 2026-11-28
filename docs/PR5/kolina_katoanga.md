# Kolina Katoanga

## PR5 Individual Risk Assessment

The team feature is user account creation, login, and logout. I will be working on improving the inherited login code and connecting it to the new account feature.

---

## Risk K-R1: Refactoring login state could break existing hazard-report behavior

- **CTC statement:** Given that the inherited login code controls which parts of the RoadWatch interface are visible, there is concern that changing the login state logic could unintentionally break the existing pin, map, or hazard-report workflow.
- **Category:** Technical
- **Probability:** 0.3
- **Impact:** 3 — Critical
- **Cost:** 2 days
- **Exposure:** 0.6
- **Owner:** Kolina Katoanga
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** Before changing the login code, document the current behavior and test the pin, hazard-report form, report submission, and logout flow. Make small changes and run the existing tests after each change.
- **Monitoring:** Check whether users can still place a pin, open the hazard-report form, submit a report, and return to the normal map screen after logging in or out.
- **Management:** If the refactor breaks an existing workflow, restore the last working version, isolate the login changes, and reapply them in smaller steps before continuing.

---

## Risk K-R2: Account validation and account storage could disagree

- **CTC statement:** Given that account validation and account storage are separate parts of the new feature, there is concern that the validator and database will use different rules for usernames or passwords, causing valid accounts to be rejected or invalid accounts to be saved.
- **Category:** Technical
- **Probability:** 0.4
- **Impact:** 3 — Critical
- **Cost:** 2 days
- **Exposure:** 0.8
- **Owner:** Kolina Katoanga
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** Use the same username and password rules in the validation code, registration screen, and account database. Add tests for valid usernames, short usernames, valid passwords, and passwords that violate each rule.
- **Monitoring:** Compare the validation rules with the values that are actually saved in the database. Watch for accounts that are rejected even though they meet the requirements or accounts that are saved when they should be rejected.
- **Management:** If the validation and database rules do not match, temporarily stop connecting the registration screen to storage, correct the shared rules, and rerun the account tests before continuing.

---

## Risk K-R3: The account database and login interface may use different assumptions

- **CTC statement:** Given that the account database and login interface may be developed by different teammates, there is concern that they will use different field names, return values, or error behavior, causing integration rework.
- **Category:** Project / People
- **Probability:** 0.5
- **Impact:** 2 — Critical
- **Cost:** 2 days
- **Exposure:** 1.0
- **Owner:** Kolina Katoanga
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** Agree on the account data fields, repository functions, return values, and error messages before connecting the interface to the database. Write the agreed interface in the team documentation and review it with the teammate responsible for account storage.
- **Monitoring:** Check whether the login screen and account repository use the same field names and whether both sides handle successful and unsuccessful login attempts in the same way.
- **Management:** If the two parts do not connect correctly, pause integration, agree on one interface, assign one person to update the affected code, and test registration and login together.

---

## Technical Learning

This risk analysis helped me understand that changing login code can affect more than the login screen. The login state is connected to the rest of the application, so changing it could affect the map, pin, hazard-report form, and report-submission workflow. I also learned that the validation rules, database structure, and user interface must agree for registration and login to work reliably. Testing each part separately and then testing the full feature together will help identify problems early.

---

## AI Disclosure

I used ChatGPT to help interpret the PR5 requirements.
