# Auth + Billing API (черновой контракт)

## Auth

### POST /v1/auth/login
Request:
```json
{
  "email": "demo@vpn.app",
  "password": "qwerty1"
}
```
Response:
```json
{
  "userId": "user_001",
  "email": "demo@vpn.app",
  "accessToken": "...",
  "refreshToken": "..."
}
```

### POST /v1/auth/refresh
Request:
```json
{
  "refreshToken": "..."
}
```
Response: новый `accessToken` + `refreshToken`.

## Billing

### POST /v1/billing/verify
Request:
```json
{
  "platform": "android",
  "purchaseToken": "...",
  "productId": "vpn_monthly"
}
```
Response:
```json
{
  "plan": "MONTHLY",
  "status": "ACTIVE",
  "expiresAtIso": "2027-12-31T23:59:59Z"
}
```

### GET /v1/billing/subscription
Response: текущее состояние подписки пользователя.

