package com.atividadeum.apptarefas.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.atividadeum.apptarefas.data.TaskCategory
import com.atividadeum.apptarefas.data.TaskRepository

/**
 * Receptor disparado pelo [AlarmManager] no horário programado da tarefa.
 *
 * Ele exibe a notificação e, em seguida, reagenda o mesmo lembrete para o dia
 * seguinte, criando o efeito de lembrete diário recorrente.
 */
class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getIntExtra(EXTRA_TASK_ID, -1)
        val title = intent.getStringExtra(EXTRA_TITLE) ?: "Tarefa"
        val categoryName = intent.getStringExtra(EXTRA_CATEGORY) ?: TaskCategory.OUTRO.name
        val category = runCatching {
            TaskCategory.valueOf(categoryName)
        }.getOrDefault(TaskCategory.OUTRO)

        // 1) Exibe a notificação com o nome da tarefa e a mensagem personalizada.
        NotificationHelper.showReminder(context, taskId, title, category)

        // 2) Reagenda para o próximo dia, caso a tarefa ainda exista e esteja ativa.
        val task = TaskRepository(context).getById(taskId)
        if (task != null && task.enabled) {
            ReminderScheduler(context).schedule(task)
        }
    }

    companion object {
        const val EXTRA_TASK_ID = "extra_task_id"
        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_CATEGORY = "extra_category"
    }
}
