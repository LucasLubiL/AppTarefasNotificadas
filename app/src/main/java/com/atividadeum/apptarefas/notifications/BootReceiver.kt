package com.atividadeum.apptarefas.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.atividadeum.apptarefas.data.TaskRepository

/**
 * Reagenda todos os lembretes ativos após o dispositivo ser reiniciado.
 *
 * Alarmes do [android.app.AlarmManager] são perdidos quando o aparelho desliga;
 * este receptor os recria a partir das tarefas salvas no [TaskRepository].
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return

        NotificationHelper.createChannel(context)
        val scheduler = ReminderScheduler(context)
        TaskRepository(context).tasks.value
            .filter { it.enabled }
            .forEach { scheduler.schedule(it) }
    }
}
