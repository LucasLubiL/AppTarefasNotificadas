package com.atividadeum.apptarefas.data

/**
 * Modos de tema suportados pelo aplicativo.
 *
 * - [SYSTEM]: acompanha a configuração do sistema operacional.
 * - [LIGHT]:  força o tema claro.
 * - [DARK]:   força o tema escuro.
 */
enum class ThemeMode(val label: String) {
    SYSTEM("Padrão do sistema"),
    LIGHT("Claro"),
    DARK("Escuro")
}
