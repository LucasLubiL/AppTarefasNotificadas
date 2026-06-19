package com.atividadeum.apptarefas.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.atividadeum.apptarefas.data.Task
import com.atividadeum.apptarefas.data.TaskCategory
import com.atividadeum.apptarefas.data.TaskRepository
import com.atividadeum.apptarefas.data.ThemeMode
import com.atividadeum.apptarefas.data.ThemePreference
import com.atividadeum.apptarefas.notifications.ReminderScheduler

/**
 * ViewModel que conecta a interface (Compose) aos dados e ao agendamento.
 *
 * Mantém a lista de tarefas e a preferência de tema, e garante que toda
 * alteração na tarefa reflita também nos alarmes de notificação.
 */
class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TaskRepository(application)
    private val themePreference = ThemePreference(application)
    private val scheduler = ReminderScheduler(application)

    /** Lista de tarefas observada pela tela. */
    val tasks = repository.tasks

    /** Modo de tema atual (claro/escuro/sistema) observado pela tela. */
    val themeMode = themePreference.mode

    /**
     * Cria uma nova tarefa ou atualiza uma existente e (re)agenda o lembrete.
     *
     * @param existingId id da tarefa sendo editada, ou null para uma nova.
     */
    fun saveTask(
        existingId: Int?,
        title: String,
        category: TaskCategory,
        hour: Int,
        minute: Int
    ) {
        val id = existingId ?: repository.nextId()
        val task = Task(
            id = id,
            title = title.trim(),
            category = category,
            hour = hour,
            minute = minute,
            enabled = true
        )
        repository.upsert(task)
        scheduler.schedule(task)
    }

    /** Ativa ou desativa o lembrete de uma tarefa. */
    fun setEnabled(task: Task, enabled: Boolean) {
        val updated = task.copy(enabled = enabled)
        repository.upsert(updated)
        if (enabled) scheduler.schedule(updated) else scheduler.cancel(updated)
    }

    /** Exclui a tarefa e cancela seu alarme. */
    fun deleteTask(task: Task) {
        scheduler.cancel(task)
        repository.delete(task.id)
    }

    /** Atualiza e persiste a preferência de tema. */
    fun setThemeMode(mode: ThemeMode) {
        themePreference.setMode(mode)
    }
}
