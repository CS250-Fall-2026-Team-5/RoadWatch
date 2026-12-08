# Jordan Baugh

## PR5 Individual Risk Assessment

The team feature is user account creation, login, and logout. I will be responsible for the account database, including formatting, storing, and retrieving account information.

---

## Risk JB-R1: No bot protection or email verification

- **CTC statement:** Given that there is no email verification or bot protection, then there is concern that the SQLite database will be flooded with accounts from bots with no way to tell the difference between real account and bot accounts.
- **Category:** Technical
- **Probability:** 0.6
- **Impact:** 2 - Critical
- **Cost:** 4 days
- **Exposure:** 2.4
- **Owner:** Jordan Baugh
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** Implement a check that stops too many accounts from being created within a certain timeframe.
- **Monitoring:** Keep an eye on the accounts that are created when this check is set off for accounts with randomly generated usernames, or ones generated in a similar pattern (i.e. JohnSmith-### where the # are numbers or characters).
- **Management:** Remove any accounts that are almost certainly believed to be bots, monitor the other accounts for suspicious activity.

---

## Risk JB-R2: Users can submit unlimited reports

- **CTC statement:** Given that anyone can submit as many reports as they want, then there is concern that users could spam endless false reports that would confuse other users and overload the database.
- **Category:** Technical
- **Probability:** 0.8
- **Impact:** 2 - Critical
- **Cost:** 2 days
- **Exposure:** 1.6
- **Owner:** Jordan Baugh
- **Status:** Open

### RMMM

- **Response:** Mitigate
- **Mitigation:** Add a hazard report limit and/or a wait-time between each report.
- **Monitoring:** Monitor incoming reports that are impossible (i.e. locations in the middle of the ocean) or improbable (i.e. BROKEN_LIGHT on a dirt road).
- **Management:** Remove reports that are impossible and those that are improbable if reports values are identical (such as images, descriptions, or geolocations).


---

## AI Disclosure
No AI was used.
