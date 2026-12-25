package com.tourisain.writeti.data

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import kotlin.math.roundToInt

class WeightStore(context: Context) {

    private val prefs = context.getSharedPreferences("writeti.weight.v1", Context.MODE_PRIVATE)

    var entries by mutableStateOf(readEntries())
        private set

    val isEmpty: Boolean get() = entries.isEmpty()

    fun latest(): WeightEntry? = entries.lastOrNull()

    fun entryFor(date: LocalDate): WeightEntry? = entries.firstOrNull { it.date == date }

    fun previousTo(entry: WeightEntry): WeightEntry? {
        val index = entries.indexOfFirst { it.date == entry.date }
        return if (index > 0) entries[index - 1] else null
    }

    fun todayEntry(): WeightEntry? = entryFor(LocalDate.now())

    fun put(date: LocalDate, kilograms: Double) {
        if (date.isAfter(LocalDate.now())) return
        val clean = ((kilograms * 10.0).roundToInt() / 10.0).coerceIn(20.0, 500.0)
        val next = entries
            .filterNot { it.date == date }
            .plus(WeightEntry(date, clean))
            .sortedBy { it.date }
        entries = next
        persist(next)
    }

    fun clear() {
        entries = emptyList()
        prefs.edit().remove(KEY_ENTRIES).apply()
    }

    private fun readEntries(): List<WeightEntry> {
        val raw = prefs.getString(KEY_ENTRIES, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val item = array.optJSONObject(i) ?: continue
                    val date = runCatching { LocalDate.parse(item.optString("d")) }.getOrNull() ?: continue
                    val kilograms = item.optDouble("kg", Double.NaN)
                    if (!kilograms.isFinite()) continue
                    if (kilograms < 20.0 || kilograms > 500.0) continue
                    if (date.isAfter(LocalDate.now())) continue
                    add(WeightEntry(date, (kilograms * 10.0).roundToInt() / 10.0))
                }
            }.distinctBy { it.date }.sortedBy { it.date }
        }.getOrDefault(emptyList())
    }

    private fun persist(list: List<WeightEntry>) {
        val array = JSONArray()
        list.forEach { entry ->
            array.put(
                JSONObject()
                    .put("d", entry.date.toString())
                    .put("kg", entry.kilograms)
            )
        }
        prefs.edit().putString(KEY_ENTRIES, array.toString()).apply()
    }

    private companion object {
        const val KEY_ENTRIES = "entries"
    }
}
