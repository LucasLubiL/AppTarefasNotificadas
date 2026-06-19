package com.atividadeum.apptarefas.data

/**
 * Categorias pré-definidas de tarefas/lembretes.
 *
 * Cada categoria já traz um emoji de identificação e uma mensagem de lembrete
 * personalizada, que é exibida na notificação enviada no horário programado.
 */
enum class TaskCategory(
    val label: String,
    val emoji: String,
    val reminderMessage: String
) {
    AGUA("Beber Água", "💧", "Hora de se hidratar! Beba um copo de água. 🥤"),
    ESTUDO("Estudar", "📚", "Bora estudar? Reserve um tempo para focar nos seus estudos."),
    MEDICAMENTO("Medicamento", "💊", "Não esqueça de tomar o seu medicamento agora."),
    EXERCICIO("Exercício", "🏃", "Hora de se movimentar! Faça sua atividade física."),
    COMPROMISSO("Compromisso", "📅", "Você tem um compromisso agendado para agora."),
    OUTRO("Outro", "📝", "Você tem um lembrete agendado para este horário.")
}
