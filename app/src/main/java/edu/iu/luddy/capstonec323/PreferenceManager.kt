package edu.iu.luddy.capstonec323

import android.content.Context
import android.content.SharedPreferences


object PreferenceManager {

    private const val PREF_NAME = "fitness_prefs"
    private const val KEY_LAST_WORKOUT_TYPE = "last_workout_type"
    private const val KEY_LAST_DURATION = "last_duration"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveLastWorkout(context: Context, type: String, duration: Int) {
        getPrefs(context).edit().putString(KEY_LAST_WORKOUT_TYPE, type)
            .putInt(KEY_LAST_DURATION, duration).apply()

    }

    fun getLastWorkout(context: Context): String? {
        return getPrefs(context).getString(KEY_LAST_WORKOUT_TYPE, null)

    }

    fun getLastDuration(context: Context): Int {
        return getPrefs(context).getInt(KEY_LAST_DURATION, 0)
    }

    fun clear(context: Context){
        getPrefs(context).edit().clear().apply()
    }
}