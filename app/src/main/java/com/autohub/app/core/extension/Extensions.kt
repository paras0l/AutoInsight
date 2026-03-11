package com.autohub.app.core.extension

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun <T> Flow<T>.withLoading(): Flow<T> {
    return this
        .onStart { }
        .catch { }
}

fun Long.formatDate(pattern: String = "yyyy-MM-dd HH:mm"): String {
    val sdf = SimpleDateFormat(pattern, Locale.getDefault())
    return sdf.format(Date(this))
}

fun Int.formatCount(): String {
    return when {
        this >= 10000 -> "${this / 10000}万"
        this >= 1000 -> "${this / 1000}k"
        else -> this.toString()
    }
}
