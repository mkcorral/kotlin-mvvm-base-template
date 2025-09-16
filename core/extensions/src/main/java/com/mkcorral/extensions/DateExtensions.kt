package com.mkcorral.extensions

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

fun String.toDate(format: String): Date? {
    val dateFormatter = SimpleDateFormat(format, Locale.getDefault())
    var parsedDate: Date? = null
    try {
        parsedDate = dateFormatter.parse(this)
    } catch (ignored: ParseException) {
        ignored.printStackTrace()
    }
    return parsedDate
}

fun Date.now(pattern: String?): String = SimpleDateFormat(pattern, Locale.getDefault()).format(this)

fun Date.now() = Date()

fun Date.tomorrow() = addDate(1)

fun Date.yesterday() = addDate(-1)

fun Date.shortTime(): String = SimpleDateFormat("h:mmaa", Locale.getDefault()).format(this)

fun Date.shortDate(): String = SimpleDateFormat("d MMM", Locale.getDefault()).format(this)

fun Date.week(): String = SimpleDateFormat("EEE", Locale.getDefault()).format(this)

fun Date.currentTime(is24HourClock: Boolean = true): String {
    val timePattern = if (is24HourClock) "hh:mm:ss" else "hh:mm:ss aa"
    val timeFormatter = SimpleDateFormat(timePattern, Locale.getDefault())
    return timeFormatter.format(this)
}

internal fun Date.addDate(value: Int): Date {
    val calendar = Calendar.getInstance()
    calendar.add(Calendar.DATE, value)
    return calendar.time
}
