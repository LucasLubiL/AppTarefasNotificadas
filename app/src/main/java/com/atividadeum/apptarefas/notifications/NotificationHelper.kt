package com.atividadeum.apptarefas.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.atividadeum.apptarefas.MainActivity
import com.atividadeum.apptarefas.R
import com.atividadeum.apptarefas.data.TaskCategory

/**
 * Centraliza a criação do canal e a exibição das notificações de lembrete.
 */
object NotificationHelper {

    const val CHANNEL_ID = "lembretes_tarefas"
    private const val CHANNEL_NAME = "Lembretes de Tarefas"
    private const val CHANNEL_DESCRIPTION =
        "Notificações enviadas no horário programado de cada tarefa."

    /** Cria o canal de notificação (obrigatório a partir do Android 8 / API 26). */
    fun createChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = CHANNEL_DESCRIPTION
            }
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    /**
     * Exibe a notificação de uma tarefa, mostrando o nome da tarefa e a
     * mensagem de lembrete personalizada da categoria.
     */
    fun showReminder(context: Context, taskId: Int, title: String, category: TaskCategory) {
        // No Android 13+ a notificação só aparece se a permissão tiver sido concedida.
        if (ContextCompat.checkSelfPermission(
                context,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED &&
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
        ) {
            return
        }

        // Toque na notificação abre o aplicativo.
        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val contentIntent = PendingIntent.getActivity(
            context,
            taskId,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_reminder)
            .setContentTitle("${category.emoji} $title")
            .setContentText(category.reminderMessage)
            .setStyle(NotificationCompat.BigTextStyle().bigText(category.reminderMessage))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setAutoCancel(true)
            .setContentIntent(contentIntent)
            .build()

        NotificationManagerCompat.from(context).notify(taskId, notification)
    }
}
