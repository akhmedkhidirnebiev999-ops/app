package com.example.vpn.data

import com.example.vpn.domain.CountryServer
import com.example.vpn.domain.ServerCategory

object CountriesRepository {
    val countries: List<CountryServer> = listOf(
        CountryServer(id = "nl", countryRu = "Нидерланды", countryCode = "NL"),
        CountryServer(id = "de", countryRu = "Германия", countryCode = "DE"),
        CountryServer(id = "fi", countryRu = "Финляндия", countryCode = "FI"),
        CountryServer(id = "us", countryRu = "США", countryCode = "US"),
        CountryServer(id = "gb", countryRu = "Великобритания", countryCode = "GB"),
        CountryServer(id = "sg", countryRu = "Сингапур", countryCode = "SG"),
        CountryServer(id = "in", countryRu = "Индия", countryCode = "IN"),
        CountryServer(id = "md", countryRu = "Молдова", countryCode = "MD"),
        CountryServer(id = "kz", countryRu = "Казахстан", countryCode = "KZ"),
        CountryServer(id = "ru", countryRu = "Россия", countryCode = "RU"),
        CountryServer(id = "se", countryRu = "Швеция", countryCode = "SE"),
        CountryServer(id = "se_reserve", countryRu = "Швеция (Резерв)", countryCode = "SE", category = ServerCategory.RESERVE),
        CountryServer(id = "se_whitelist", countryRu = "Швеция (Белый список)", countryCode = "SE", category = ServerCategory.WHITELIST),
        CountryServer(id = "ru_whitelist", countryRu = "Россия (Белый список)", countryCode = "RU", category = ServerCategory.WHITELIST),
        CountryServer(id = "pl", countryRu = "Польша", countryCode = "PL"),
        CountryServer(id = "pl_reserve", countryRu = "Польша (Резерв)", countryCode = "PL", category = ServerCategory.RESERVE),
        CountryServer(id = "br", countryRu = "Бразилия", countryCode = "BR"),
        CountryServer(id = "ng", countryRu = "Нигерия", countryCode = "NG"),
        CountryServer(id = "jp", countryRu = "Япония", countryCode = "JP"),
        CountryServer(id = "tr", countryRu = "Турция", countryCode = "TR"),
        CountryServer(id = "tr_reserve", countryRu = "Турция (Резерв)", countryCode = "TR", category = ServerCategory.RESERVE),
        CountryServer(id = "fr", countryRu = "Франция", countryCode = "FR")
    )
}
