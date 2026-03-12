package com.example.vpn.domain

data class UserSession(
    val userId: String,
    val email: String,
    val accessToken: String,
    val refreshToken: String
)

enum class AuthStatus {
    LOGGED_OUT,
    AUTHENTICATING,
    LOGGED_IN,
    AUTH_ERROR
}
