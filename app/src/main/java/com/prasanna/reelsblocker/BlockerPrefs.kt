package com.prasanna.reelsblocker

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object BlockerPrefs {
    private const val PREFS_NAME = "reels_blocker_prefs"
    private const val KEY_ENABLED = "is_enabled"
    private const val KEY_COUNT = "blocked_count"
    private const val KEY_DATE = "blocked_date"
    private const val KEY_WEEK_COUNT = "week_count"
    private const val KEY_WEEK = "week_key"
    private const val KEY_TOTAL = "total_count"

    private fun prefs(c: Context) = c.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun isEnabled(context: Context) = prefs(context).getBoolean(KEY_ENABLED, true)

    fun setEnabled(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply()
    }

    private fun today() = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun thisWeek(): String {
        val cal = Calendar.getInstance()
        return "${cal.get(Calendar.YEAR)}-${cal.get(Calendar.WEEK_OF_YEAR)}"
    }

    fun getTodayCount(context: Context): Int {
        val p = prefs(context)
        return if (p.getString(KEY_DATE, "") == today()) p.getInt(KEY_COUNT, 0) else 0
    }

    fun getWeekCount(context: Context): Int {
        val p = prefs(context)
        return if (p.getString(KEY_WEEK, "") == thisWeek()) p.getInt(KEY_WEEK_COUNT, 0) else 0
    }

    fun getTotalCount(context: Context) = prefs(context).getInt(KEY_TOTAL, 0)

    fun incrementCount(context: Context) {
        prefs(context).edit()
            .putString(KEY_DATE, today())
            .putInt(KEY_COUNT, getTodayCount(context) + 1)
            .putString(KEY_WEEK, thisWeek())
            .putInt(KEY_WEEK_COUNT, getWeekCount(context) + 1)
            .putInt(KEY_TOTAL, getTotalCount(context) + 1)
            .apply()
    }
}