package com.app.clickretina

data class UserResponse(
    val user: User?
)

data class User(
    val username: String?,
    val name: String?,
    val avatar: String?,
    val location: Location?,
    val social: Social?,
    val statistics: Stats?
)

data class Location(
    val city: String?,
    val country: String?
)

data class Social(
    val website: String?,
    val profiles: List<Profile>?
)

data class Profile(
    val platform: String?,
    val url: String?
)

data class Stats(
    val followers: Int?,
    val following: Int?
)
