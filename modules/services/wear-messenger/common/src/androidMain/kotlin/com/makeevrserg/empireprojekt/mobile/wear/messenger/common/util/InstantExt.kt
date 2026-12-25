package com.makeevrserg.empireprojekt.mobile.wear.messenger.common.util

import java.text.SimpleDateFormat
import java.util.Locale
import kotlin.time.Instant

internal fun Instant?.formatClockTime(): String {
    val clockTimePattern = "HH:mm:ss"
    val emptyClockPlaceholder = "..."
    if (this == null) return emptyClockPlaceholder
    return SimpleDateFormat(clockTimePattern, Locale.getDefault()).format(toEpochMilliseconds())
}
