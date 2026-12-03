package edu.sdsu.cs250.team5.road_watch

object SessionUi {
    //text on the top button: "Logout" when someone is logged in and "Login" otherwise
    fun topButtonLabel(isLoggedIn: Boolean): String =
        if (isLoggedIn) "Logout" else "Login"

    //only a logged-in user can save a hazard report
    fun canSubmitReport(isLoggedIn: Boolean): Boolean = isLoggedIn
}