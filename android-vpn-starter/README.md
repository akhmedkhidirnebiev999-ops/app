# Android VPN Starter (с выбором стран)

Стартовый набор для приложения Android VPN с экраном выбора стран (как на примере), моделью данных серверов, авторизацией, подписками и каркасом `VpnService`.

## Что внутри

- Готовая структура данных стран/серверов (основные, резерв, белый список).
- Экран на Jetpack Compose с плитками стран в 2 колонки.
- ViewModel для состояния: выбранная страна, авторизация, подписка, VPN-статус.
- Каркас `VpnService` для последующей интеграции WireGuard/OpenVPN/Outline SDK.
- Заглушки `AuthRepository` и `BillingRepository` для быстрого старта.

## Рекомендуемый стек

- **UI:** Jetpack Compose
- **DI:** Hilt (добавить при расширении)
- **State:** `ViewModel` + `StateFlow`
- **Сеть/API:** Retrofit + OkHttp
- **Локальное хранение:** Room / DataStore
- **Auth:** backend JWT + refresh + secure storage (EncryptedSharedPreferences)
- **Billing:** Google Play Billing + backend verify purchase token
- **VPN-туннель:**
  - WireGuard Android library (предпочтительно по скорости и простоте)
  - или OpenVPN3 Core

## MVP-функции

1. Экран списка стран.
2. Логин/логаут.
3. Покупка подписки и восстановление покупки.
4. Выбор страны и подключение к рекомендованному серверу.
5. Кнопки Подключиться/Отключиться.
6. Показ статуса (Disconnected / Connecting / Connected / Error).

## Как развивать проект с моей помощью (AI workflow)

Просите по шагам:

1. «Сгенерируй Android проект Gradle (Kotlin DSL, Compose, minSdk 26)».
2. «Добавь экран списка стран с поиском и фильтрами (основные/резерв/white list)».
3. «Подключи backend авторизацию JWT + refresh + logout всех устройств».
4. «Подключи Google Play Billing, сделай валидацию подписки на backend».
5. «Подключи WireGuard SDK и реализуй connect/disconnect через VpnService».
6. «Сделай unit + instrumentation тесты для auth/billing/vpn сценариев».
7. «Собери CI/CD в GitHub Actions + release APK/AAB».

## Безопасность и требования

- Не хранить приватные ключи в открытом виде.
- Подписывать и шифровать конфигурации туннеля.
- Делать certificate pinning для API.
- Проверять покупку подписки на backend, а не только на клиенте.
- Пройти требования Google Play для VPN-приложений (политики прозрачности и privacy).

## Быстрый сценарий запуска

1. Создать новый проект Android Studio (Empty Compose Activity).
2. Скопировать файлы из `app/src/main/java/com/example/vpn`.
3. Добавить разрешения в `AndroidManifest.xml`:
   - `android.permission.INTERNET`
   - `android.permission.FOREGROUND_SERVICE`
   - `android.permission.BIND_VPN_SERVICE` (у сервиса)
4. Подключить выбранный VPN SDK.
5. Подключить backend auth/billing API.
6. Реализовать `connectToServer(...)` в `MyVpnService.kt`.

