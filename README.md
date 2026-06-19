<div align="center">

# 📝 AppTarefas

### Lista de Tarefas com Lembretes e Tema Claro/Escuro

Aplicativo Android para cadastrar tarefas do dia a dia e receber **notificações no horário programado** — mesmo com o app fechado.

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)

</div>

---

## 📱 Demonstração

<div align="center">

<!-- 👉 COLE SEU PRINT AQUI: substitua o link abaixo pelo caminho/URL da sua imagem -->
<img src="docs/screenshot.png" alt="Tela do AppTarefas" width="320" />

</div>

> 💡 Coloque a imagem em uma pasta `docs/` (ex.: `docs/screenshot.png`) ou arraste o print
> direto na caixa de edição do README pelo site do GitHub — ele gera o link automaticamente.

---

## 📖 Sobre o aplicativo

O **AppTarefas** é um app móvel **Android**, feito em **Kotlin** com **Jetpack Compose**,
para o cadastro de tarefas do cotidiano (estudo, hidratação, exercícios, medicamentos,
compromissos, etc.).

Cada tarefa tem um **título**, uma **categoria** e um **horário programado**. No horário
definido, o app dispara uma **notificação local** com uma mensagem personalizada da
categoria — e o lembrete continua funcionando **mesmo com o aplicativo fechado**.
O app ainda permite alternar entre **Tema Claro** e **Tema Escuro**, salvando a preferência.

> 🎓 Trabalho acadêmico da disciplina de **Desenvolvimento Mobile**.

---

## ✨ Recursos implementados

- ✅ **Cadastro de tarefas** com título, categoria e horário (seletor de hora `TimePicker`).
- ✅ **Categorias prontas**: Beber Água 💧, Estudar 📚, Medicamento 💊, Exercício 🏃,
  Compromisso 📅 e Outro 📝 — cada uma com sua própria mensagem de lembrete.
- ✅ **Notificações locais agendadas** com `AlarmManager`, exibindo o nome da tarefa
  e uma mensagem personalizada; funcionam **mesmo com o app fechado**.
- ✅ **Lembretes diários recorrentes**: ao disparar, o lembrete é reagendado para o
  próximo dia automaticamente.
- ✅ **Reagendamento após reinício** do aparelho (`BootReceiver` + `BOOT_COMPLETED`).
- ✅ **Tema Claro / Escuro / Padrão do Sistema** com alternância pelo menu superior,
  cobrindo toda a interface e **persistindo** a escolha do usuário.
- ✅ **Ativar/desativar**, **editar** e **excluir** tarefas.
- ✅ **Persistência local** das tarefas (sem perder os dados ao fechar o app).
- ✅ Solicitação da permissão de notificações no **Android 13+**.
- ✅ **Aviso inteligente de permissões**: quando falta a permissão de notificações ou
  de alarmes exatos, um banner é exibido com atalhos que levam direto às configurações
  corretas — evitando que os lembretes falhem em silêncio.

---

## 🛠️ Tecnologias e conceitos

| Área | Tecnologia |
|------|------------|
| Linguagem | Kotlin |
| Interface | Jetpack Compose + Material 3 |
| Arquitetura | ViewModel (`AndroidViewModel`) + `StateFlow` |
| Notificações | `AlarmManager` + `BroadcastReceiver` + `NotificationCompat` |
| Persistência | `SharedPreferences` (tarefas serializadas em JSON) |
| Min SDK | 24 (Android 7.0) |
| Target/Compile SDK | 36 |

---

## 📁 Estrutura do projeto

```
app/src/main/java/com/atividadeum/apptarefas/
├── MainActivity.kt                 # Activity principal, tema e permissões
├── data/
│   ├── Task.kt                     # Modelo da tarefa
│   ├── TaskCategory.kt             # Categorias (emoji + mensagem de lembrete)
│   ├── TaskRepository.kt           # Persistência das tarefas (JSON em SharedPreferences)
│   ├── ThemeMode.kt                # Enum do modo de tema
│   └── ThemePreference.kt          # Persistência da preferência de tema
├── notifications/
│   ├── NotificationHelper.kt       # Criação do canal e exibição da notificação
│   ├── ReminderScheduler.kt        # Agenda/cancela alarmes (AlarmManager)
│   ├── ReminderReceiver.kt         # Recebe o alarme e mostra a notificação
│   └── BootReceiver.kt             # Reagenda os lembretes após reiniciar o aparelho
└── ui/
    ├── TaskViewModel.kt            # Estado da UI e regras de negócio
    ├── TaskListScreen.kt           # Tela principal (lista, FAB, menu de tema)
    ├── AddEditTaskDialog.kt        # Diálogo de cadastro/edição + seletores
    ├── PermissionsBanner.kt        # Aviso/atalho para permissões faltantes
    └── theme/                      # Cores, tipografia e definição do tema
```

---

## ▶️ Como executar

### Pré-requisitos
- [Android Studio](https://developer.android.com/studio) (versão recente).
- JDK 11+ (já incluso no Android Studio).
- Um emulador Android **ou** um dispositivo físico com depuração USB ativada.

### Passos
1. Clone o repositório:
   ```bash
   git clone https://github.com/<seu-usuario>/AppTarefas.git
   ```
2. Abra a pasta do projeto no **Android Studio** (`File > Open`).
3. Aguarde o **Gradle Sync** baixar as dependências.
4. Selecione um emulador/dispositivo e clique em **Run ▶ (Shift+F10)**.

### 🔔 Testando as notificações
1. Ao abrir o app pela primeira vez, **conceda a permissão de notificações**.
2. Toque em **"Nova tarefa"**, informe um título, escolha uma categoria e defina um
   horário **1 ou 2 minutos à frente** do horário atual.
3. Salve e **aguarde** (pode minimizar ou fechar o app) — a notificação aparecerá
   no horário definido.

> 💡 Em alguns aparelhos (Xiaomi, Samsung, etc.) é preciso permitir
> **"Alarmes e lembretes"** e desativar a otimização de bateria do app para que o
> alarme dispare no horário exato. O próprio app exibe um aviso com atalho quando
> alguma dessas permissões está faltando.

### 🎨 Testando a alternância de tema
- Toque no ícone de **engrenagem ⚙️** na barra superior e escolha
  **Claro**, **Escuro** ou **Padrão do sistema**. A escolha é mantida ao reabrir o app.

---

## 🎥 Vídeo de demonstração

📺 **YouTube (não listado):** `https://youtu.be/SEU_VIDEO_AQUI`

O vídeo demonstra:
1. A criação de tarefas;
2. O funcionamento das notificações no horário programado;
3. A alternância entre os temas claro e escuro.

---

## 👤 Autor

Trabalho acadêmico — **Desenvolvimento Mobile**.
