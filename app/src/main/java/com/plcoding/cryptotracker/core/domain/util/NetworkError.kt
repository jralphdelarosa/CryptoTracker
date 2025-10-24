package com.plcoding.cryptotracker.core.domain.util

/**
 * Created by John Ralph Dela Rosa on 10/20/2025.
 */
enum class NetworkError: Error {
    REQUEST_TIMEOUT,
    TOO_MANY_REQUESTS,
    NO_INTERNET,
    SERVER_ERROR,
    SERIALIZATION,
    UNKOWN,
}