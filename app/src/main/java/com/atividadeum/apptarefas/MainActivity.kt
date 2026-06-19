package com.atividadeum.apptarefas

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.atividadeum.apptarefas.data.ThemeMode
import com.atividadeum.apptarefas.notifications.NotificationHelper
import com.atividadeum.apptarefas.ui.TaskListScreen
import com.atividadeum.apptarefas.ui.TaskViewModel
import com.atividadeum.apptarefas.ui.theme.AppTarefasTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Garante que o canal de notificação exista antes de qualquer alarme.
        NotificationHelper.createChannel(this)

        enableEdgeToEdge()
        setContent {
            val taskViewModel: TaskViewModel = viewModel()
            val themeMode by taskViewModel.themeMode.collectAsState()

            val darkTheme = when (themeMode) {
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            AppTarefasTheme(darkTheme = darkTheme) {
                RequestNotificationPermission()
                TaskListScreen(viewModel = taskViewModel)
            }
        }
    }
}

/**
 * Solicita a permissão de notificações (POST_NOTIFICATIONS) no Android 13+.
 * Em versões anteriores a permissão é concedida automaticamente.
 */
@Composable
private fun RequestNotificationPermission() {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { /* O usuário decide; o app funciona mesmo sem a permissão. */ }
    )

    LaunchedEffect(Unit) {
        launcher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
    }
}
