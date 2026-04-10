package com.SDE.stocksapp.util

import java.util.Locale

/**
 * Formats a nullable string representing a price into a standard currency format.
 *
 * If the string is null or cannot be converted to a number, it defaults to 0.0.
 *
 * @receiver The string value representing the price
 * @return Formatted price string with two decimal places (e.g., "$12.34")
 */
fun String?.formatPrice(): String {
    val value = this?.toDoubleOrNull() ?: 0.0
    return String.format(Locale.US, "$%.2f", value)
}

/**
 * Formats a nullable string representing a percentage into a standard percentage format.
 *
 * If the string is null or equals "None", it returns "0.00%".
 *
 * @receiver The string value representing the percentage
 * @return Formatted percentage string with two decimal places (e.g., "12.34%")
 */
fun String?.formatPercentage(): String {
    if (this == null || this == "None") return "0.00%"
    val cleanString = this.replace("%", "")
    val value = cleanString.toDoubleOrNull() ?: 0.0
    return String.format(Locale.US, "%.2f%%", value)
}
