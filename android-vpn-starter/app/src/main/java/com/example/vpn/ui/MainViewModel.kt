package com.example.vpn.ui

import androidx.lifecycle.ViewModel
import com.example.vpn.auth.AuthRepository
import com.example.vpn.billing.BillingRepository
import com.example.vpn.data.CountriesRepository
import com.example.vpn.domain.AuthStatus
import com.example.vpn.domain.CountryServer
import com.example.vpn.domain.SubscriptionPlan
import com.example.vpn.domain.SubscriptionState
import com.example.vpn.domain.SubscriptionStatus
import com.example.vpn.domain.UserSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class ConnectionStatus {
    DISCONNECTED,
    CONNECTING,
    CONNECTED,
    ERROR
}

class MainViewModel(
    private val authRepository: AuthRepository = AuthRepository(),
    private val billingRepository: BillingRepository = BillingRepository()
) : ViewModel() {
    private val _countries = MutableStateFlow(CountriesRepository.countries)
    val countries: StateFlow<List<CountryServer>> = _countries.asStateFlow()

    private val _selectedServer = MutableStateFlow<CountryServer?>(null)
    val selectedServer: StateFlow<CountryServer?> = _selectedServer.asStateFlow()

    private val _status = MutableStateFlow(ConnectionStatus.DISCONNECTED)
    val status: StateFlow<ConnectionStatus> = _status.asStateFlow()

    private val _authStatus = MutableStateFlow(AuthStatus.LOGGED_OUT)
    val authStatus: StateFlow<AuthStatus> = _authStatus.asStateFlow()

    private val _userSession = MutableStateFlow<UserSession?>(null)
    val userSession: StateFlow<UserSession?> = _userSession.asStateFlow()

    private val _subscriptionState = MutableStateFlow(SubscriptionState())
    val subscriptionState: StateFlow<SubscriptionState> = _subscriptionState.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    fun selectServer(server: CountryServer) {
        _selectedServer.value = server
    }

    fun signIn(email: String, password: String) {
        _authStatus.value = AuthStatus.AUTHENTICATING
        val result = authRepository.signIn(email, password)
        result.onSuccess {
            _userSession.value = it
            _authStatus.value = AuthStatus.LOGGED_IN
            _message.value = "Вход выполнен: ${it.email}"
        }.onFailure {
            _authStatus.value = AuthStatus.AUTH_ERROR
            _message.value = it.message
        }
    }

    fun signOut() {
        authRepository.signOut()
        _userSession.value = null
        _authStatus.value = AuthStatus.LOGGED_OUT
        _status.value = ConnectionStatus.DISCONNECTED
        _message.value = "Вы вышли из аккаунта"
    }

    fun buySubscription(plan: SubscriptionPlan) {
        _subscriptionState.value = _subscriptionState.value.copy(status = SubscriptionStatus.PENDING)
        val result = billingRepository.purchase(plan)
        result.onSuccess {
            _subscriptionState.value = it
            _message.value = "Подписка активирована: ${it.plan.title}"
        }.onFailure {
            _subscriptionState.value = _subscriptionState.value.copy(status = SubscriptionStatus.PAYMENT_ERROR)
            _message.value = it.message
        }
    }

    fun restoreSubscription() {
        val result = billingRepository.restore()
        result.onSuccess {
            _subscriptionState.value = it
            _message.value = "Подписка восстановлена"
        }.onFailure {
            _message.value = it.message
        }
    }

    fun connect() {
        when {
            _userSession.value == null -> {
                _status.value = ConnectionStatus.ERROR
                _message.value = "Сначала войдите в аккаунт"
                return
            }

            _subscriptionState.value.status != SubscriptionStatus.ACTIVE -> {
                _status.value = ConnectionStatus.ERROR
                _message.value = "Нужна активная подписка"
                return
            }

            _selectedServer.value == null -> {
                _status.value = ConnectionStatus.ERROR
                _message.value = "Выберите страну"
                return
            }
        }

        _status.value = ConnectionStatus.CONNECTING
        // TODO: здесь вызов вашего VPN use-case/service.
        _status.value = ConnectionStatus.CONNECTED
        _message.value = "VPN подключен"
    }

    fun disconnect() {
        _status.value = ConnectionStatus.DISCONNECTED
        _message.value = "VPN отключен"
    }
}
