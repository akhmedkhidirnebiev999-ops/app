package com.example.vpn.domain

enum class SubscriptionPlan(val title: String, val priceLabel: String) {
    FREE("Free", "0 ₽/мес"),
    MONTHLY("Monthly", "299 ₽/мес"),
    YEARLY("Yearly", "2 490 ₽/год")
}

enum class SubscriptionStatus {
    INACTIVE,
    PENDING,
    ACTIVE,
    EXPIRED,
    PAYMENT_ERROR
}

data class SubscriptionState(
    val plan: SubscriptionPlan = SubscriptionPlan.FREE,
    val status: SubscriptionStatus = SubscriptionStatus.INACTIVE,
    val expiresAtIso: String? = null
)
