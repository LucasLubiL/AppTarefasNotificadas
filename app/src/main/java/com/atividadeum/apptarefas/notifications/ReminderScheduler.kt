package com.atividadeum.apptarefas.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.atividadeum.apptarefas.data.Task
import java.util.Calendar

/**
 * Agenda e cancela os lembretes usando o [AlarmManager].
 *
 * Cada tarefa é agendada para o próximo horário "HH:mm" e se repete diariamente:
 * quando o alarme dispara, o [ReminderReceiver] agenda novamente para o dia
 * seguinte. Por usar o AlarmManager, o lembrete funciona mesmo com o app fechado.
 */
class ReminderScheduler(private val context: Context) {

    private val alarmManager =
        context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    /** Agenda (ou reagenda) o alarme de uma tarefa ativa. */
    fun schedule(task: Task) {
        if (!task.enabled) return

        val pendingIntent = buildPendingIntent(task)
        val triggerAtMillis = nextTriggerMillis(task.hour, task.minute)

        if (canScheduleExact()) {
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerAtMillis,
                pendingIntent
            )
        } else {
            // Fallback: alarme inexato, caso a permissão de alarme exato não exista.
            alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerAtMillis,
                pendingIntent
            )
        }
    }

    /** Cancela o alarme de uma tarefa (ao desativar ou excluir). */
    fun cancel(task: Task) {
        alarmManager.cancel(buildPendingIntent(task))
    }

    private fun buildPendingIntent(task: Task): PendingIntent {
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra(ReminderReceiver.EXTRA_TASK_ID, task.id)
            putExtra(ReminderReceiver.EXTRA_TITLE, task.title)
            putExtra(ReminderReceiver.EXTRA_CATEGORY, task.category.name)
        }
        return PendingIntent.getBroadcast(
            context,
            task.id, // requestCode único por tarefa
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    /** Calcula o próximo horário (hoje ou amanhã) em milissegundos. */
    private fun nextTriggerMillis(hour: Int, minute: Int): Long {
        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        // Se o horário de hoje já passou, agenda para amanhã.
        if (target.timeInMillis <= now.timeInMillis) {
            target.add(Calendar.DAY_OF_YEAR, 1)
        }
        return target.timeInMillis
    }

    private fun canScheduleExact(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            alarmManager.canScheduleExactAlarms()
        } else {
            true
        }
    }
}
