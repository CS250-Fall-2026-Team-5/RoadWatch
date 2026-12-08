package edu.sdsu.cs250.team5.road_watch

/*
val id: Long --- The identifier to each report
val username: String --- The username / identifier of the account
val password: String --- A hashed string of the password
 */
data class Account (
    val id: Long,
    val username: String,
    val password: String
)