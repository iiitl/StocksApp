package com.SDE.stocksapp.util
/**
 * Contains constant values used across the application such as API keys and base URLs.
 */
class Constants {
    companion object {

        /**
         * API key used to authenticate requests to the stock API.
         *
         * Note: This should not be exposed in public repositories.
         */
        const val API_KEY = "PFFOYIBX37Z89SZI" // Remove this before pushing on github

        /**
         * Base URL for all API requests.
         */
        const val BASE_URL = "https://www.alphavantage.co"

        /**
         * Represents different time periods for stock data filtering.
         */
        enum class TimePeriod { ONE_DAY, ONE_WEEK, ONE_MONTH, THREE_MONTHS, SIX_MONTHS, ONE_YEAR }

    }
}