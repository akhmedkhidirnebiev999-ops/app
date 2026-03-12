package com.example.vpn.domain

enum class ServerCategory {
    PRIMARY,
    RESERVE,
    WHITELIST
}

data class CountryServer(
    val id: String,
    val countryRu: String,
    val countryCode: String,
    val category: ServerCategory = ServerCategory.PRIMARY,
    val city: String? = null,
    val endpoint: String? = null,
    val isOnline: Boolean = true
)
