package com.tourisain.writeti.util

import java.time.DayOfWeek
import java.time.LocalDate
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

fun formatWeight(kilograms: Double): String = String.format(Locale.US, "%.1f", kilograms)

fun formatDelta(delta: Double): String {
    val rounded = (abs(delta) * 10.0).roundToInt() / 10.0
    return when {
        abs(delta) < 0.05 -> "±0.0"
        delta > 0 -> "+" + String.format(Locale.US, "%.1f", rounded)
        else -> "−" + String.format(Locale.US, "%.1f", rounded)
    }
}

fun LocalDate.weekdayZh(): String = when (dayOfWeek) {
    DayOfWeek.MONDAY -> "周一"
    DayOfWeek.TUESDAY -> "周二"
    DayOfWeek.WEDNESDAY -> "周三"
    DayOfWeek.THURSDAY -> "周四"
    DayOfWeek.FRIDAY -> "周五"
    DayOfWeek.SATURDAY -> "周六"
    DayOfWeek.SUNDAY -> "周日"
}

fun LocalDate.monthDayZh(): String = "${monthValue}月${dayOfMonth}日"

fun LocalDate.compactDate(): String {
    val currentYear = LocalDate.now().year
    return if (year == currentYear) {
        String.format(Locale.US, "%02d.%02d", monthValue, dayOfMonth)
    } else {
        String.format(Locale.US, "%04d.%02d.%02d", year, monthValue, dayOfMonth)
    }
}

fun LocalDate.relativeCaption(today: LocalDate = LocalDate.now()): String = when {
    this == today -> "今天 · ${monthDayZh()}"
    this == today.minusDays(1) -> "昨天 · ${monthDayZh()}"
    else -> "${monthDayZh()} · ${weekdayZh()}"
}

fun LocalDate.fullCaption(): String = "${monthDayZh()} · ${weekdayZh()}"

fun LocalDate.editorCaption(today: LocalDate = LocalDate.now()): String = when {
    this == today -> "今天 · ${monthDayZh()}"
    this == today.minusDays(1) -> "昨天 · ${monthDayZh()}"
    else -> fullCaption()
}
