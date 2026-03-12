package com.example.vpn.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vpn.domain.SubscriptionPlan

@Composable
fun CountryListScreen(viewModel: MainViewModel) {
    val countries by viewModel.countries.collectAsState()
    val selected by viewModel.selectedServer.collectAsState()
    val status by viewModel.status.collectAsState()
    val authStatus by viewModel.authStatus.collectAsState()
    val user by viewModel.userSession.collectAsState()
    val subscription by viewModel.subscriptionState.collectAsState()
    val message by viewModel.message.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(text = "Авторизация: $authStatus")
        Text(text = "Пользователь: ${user?.email ?: "гость"}")
        Text(text = "Подписка: ${subscription.plan.title} (${subscription.status})")
        Text(text = "Статус VPN: $status", style = MaterialTheme.typography.titleMedium)
        if (message != null) Text(text = "Сообщение: $message")

        Button(onClick = { viewModel.signIn("demo@vpn.app", "qwerty1") }, modifier = Modifier.fillMaxWidth()) {
            Text("Войти (demo)")
        }
        Button(onClick = { viewModel.signOut() }, modifier = Modifier.fillMaxWidth()) {
            Text("Выйти")
        }

        Button(onClick = { viewModel.buySubscription(SubscriptionPlan.MONTHLY) }, modifier = Modifier.fillMaxWidth()) {
            Text("Купить подписку (месяц)")
        }
        Button(onClick = { viewModel.restoreSubscription() }, modifier = Modifier.fillMaxWidth()) {
            Text("Восстановить покупку")
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(countries, key = { it.id }) { country ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.selectServer(country) }
                ) {
                    Text(
                        text = "${countryEmoji(country.countryCode)} ${country.countryRu}",
                        modifier = Modifier.padding(14.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        Text(text = "Выбрано: ${selected?.countryRu ?: "—"}")

        Button(
            onClick = { viewModel.connect() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Подключиться")
        }

        Button(
            onClick = { viewModel.disconnect() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Отключиться")
        }
    }
}

private fun countryEmoji(countryCode: String): String {
    return countryCode.uppercase().map { char ->
        Character.toChars(char.code + 127397).concatToString()
    }.joinToString("")
}
