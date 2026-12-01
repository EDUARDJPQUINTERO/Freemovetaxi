package com.example.freemovetaxi.data.network

sealed class ResultState<out T> {

    data class Success<T>(
        val data: T
    ) : ResultState<T>()

    data class Failure(
        val message: String
    ) : ResultState<Nothing>()

    object Loading : ResultState<Nothing>()

}