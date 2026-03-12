package com.example.vpn.auth

import com.example.vpn.domain.UserSession

class AuthRepository {
    fun signIn(email: String, password: String): Result<UserSession> {
        if (email.isBlank() || password.length < 6) {
            return Result.failure(IllegalArgumentException("Проверьте email/пароль"))
        }

        // TODO: заменить реальным API (Retrofit) и безопасным хранением токенов.
        return Result.success(
            UserSession(
                userId = "user_001",
                email = email,
                accessToken = "demo_access_token",
                refreshToken = "demo_refresh_token"
            )
        )
    }

    fun signOut() {
        // TODO: очищать защищенное хранилище токенов.
    }
}
