package com.example.vpn.billing

import com.example.vpn.domain.SubscriptionPlan
import com.example.vpn.domain.SubscriptionState
import com.example.vpn.domain.SubscriptionStatus

class BillingRepository {
    fun purchase(plan: SubscriptionPlan): Result<SubscriptionState> {
        if (plan == SubscriptionPlan.FREE) {
            return Result.success(SubscriptionState(plan = plan, status = SubscriptionStatus.INACTIVE))
        }

        // TODO: подключить Google Play Billing и backend валидацию purchase token.
        return Result.success(
            SubscriptionState(
                plan = plan,
                status = SubscriptionStatus.ACTIVE,
                expiresAtIso = "2027-12-31T23:59:59Z"
            )
        )
    }

    fun restore(): Result<SubscriptionState> {
        // TODO: восстанавливать покупки через BillingClient + backend.
        return Result.success(
            SubscriptionState(
                plan = SubscriptionPlan.MONTHLY,
                status = SubscriptionStatus.ACTIVE,
                expiresAtIso = "2026-12-31T23:59:59Z"
            )
        )
    }
}
