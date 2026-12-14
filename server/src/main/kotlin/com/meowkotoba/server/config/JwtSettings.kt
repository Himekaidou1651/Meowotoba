package com.meowkotoba.server.config

import io.ktor.server.config.ApplicationConfig

data class JwtSettings(
    val issuer: String,
    val audience: String,
    val realm: String,
    val secret: String,
) {
    companion object {
        fun from(config: ApplicationConfig): JwtSettings {
            return JwtSettings(
                issuer = config.stringOrDefault(
                    path = "meowkotoba.jwt.issuer",
                    defaultValue = "meowkotoba",
                ),
                audience = config.stringOrDefault(
                    path = "meowkotoba.jwt.audience",
                    defaultValue = "meowkotoba-client",
                ),
                realm = config.stringOrDefault(
                    path = "meowkotoba.jwt.realm",
                    defaultValue = "meowkotoba-api",
                ),
                secret = config.stringOrDefault(
                    path = "meowkotoba.jwt.secret",
                    defaultValue = "development-only-secret-change-me",
                ),
            )
        }

        private fun ApplicationConfig.stringOrDefault(
            path: String,
            defaultValue: String,
        ): String {
            return propertyOrNull(path)?.getString() ?: defaultValue
        }
    }
}
