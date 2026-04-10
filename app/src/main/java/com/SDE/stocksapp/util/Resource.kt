package com.SDE.stocksapp.util

/**
 * A generic sealed class that represents the state of a data request.
 *
 * It can be used to handle different states such as success, error, and loading
 * while working with API calls or data operations.
 *
 * @param T The type of data being handled
 * @property data The data returned in case of success
 * @property message The error message in case of failure
 */
sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null
) {

    /**
     * Represents a successful state containing the desired data.
     *
     * @param data The successfully retrieved data
     */
    class Success<T>(data: T) : Resource<T>(data)

    /**
     * Represents an error state with an optional data and an error message.
     *
     * @param message The error message describing what went wrong
     * @param data Optional data that might be available even in case of error
     */
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)

    /**
     * Represents a loading state while data is being fetched or processed.
     */
    class Loading<T> : Resource<T>()
}