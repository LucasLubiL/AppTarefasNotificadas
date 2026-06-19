package com.atividadeum.apptarefas.data

import java.util.Locale

/**
 * Representa uma tarefa/lembrete cadastrado pelo usuário.
 *
 * @param id        identificador único (usado também como requestCode do alarme).
 * @param title     título da tarefa exibido na lista e na notificação.
 * @param category  categoria do lembrete (define emoji e mensagem padrão).
 * @param hour      hora programada (0-23) para disparar o lembrete.
 * @param minute    minuto programado (0-59).
 * @param enabled   indica se o lembrete está ativo (alarme agendado) ou não.
 */
data class Task(
    val id: Int,
    val title: String,
    val category: TaskCategory,
    val hour: Int,
    val minute: Int,
    val enabled: Boolean = true
) {
    /** Horário formatado como "HH:mm" (ex.: 08:05). */
    val formattedTime: String
        get() = String.format(Locale.getDefault(), "%02d:%02d", hour, minute)
}
