package com.atividadeum.apptarefas.data

import android.content.Context
import androidx.core.content.edit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Persiste a preferência de tema (claro/escuro/sistema) escolhida pelo usuário.
 *
 * O valor é salvo em [android.content.SharedPreferences], garantindo que a
 * escolha seja mantida mesmo após o aplicativo ser fechado e reaberto.
 */
class ThemePreference(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _mode = MutableStateFlow(load())
    val mode: StateFlow<ThemeMode> = _mode.asStateFlow()

    fun setMode(mode: ThemeMode) {
        _mode.value = mode
        prefs.edit { putString(KEY_MODE, mode.name) }
    }

    private fun load(): ThemeMode = runCatching {
        ThemeMode.valueOf(prefs.getString(KEY_MODE, ThemeMode.SYSTEM.name)!!)
    }.getOrDefault(ThemeMode.SYSTEM)

    companion object {
        private const val PREFS_NAME = "tema_prefs"
        private const val KEY_MODE = "theme_mode"
    }
}
