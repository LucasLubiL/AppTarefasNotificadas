package com.atividadeum.apptarefas.data

import android.content.Context
import androidx.core.content.edit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject

/**
 * Repositório responsável por persistir as tarefas localmente.
 *
 * A lista é salva como um texto JSON dentro de [android.content.SharedPreferences],
 * o que dispensa bibliotecas externas (Room/banco) e mantém o projeto simples,
 * mas totalmente funcional. As telas observam [tasks] para se atualizarem.
 */
class TaskRepository(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    init {
        _tasks.value = load()
    }

    /** Retorna a tarefa com o [id] informado, ou null se não existir. */
    fun getById(id: Int): Task? = _tasks.value.find { it.id == id }

    /** Gera e reserva um novo identificador único, incremental e persistente. */
    fun nextId(): Int {
        val id = prefs.getInt(KEY_NEXT_ID, 1)
        prefs.edit { putInt(KEY_NEXT_ID, id + 1) }
        return id
    }

    /** Insere uma nova tarefa ou atualiza uma existente (mesmo id). */
    fun upsert(task: Task) {
        val list = _tasks.value.toMutableList()
        val index = list.indexOfFirst { it.id == task.id }
        if (index >= 0) list[index] = task else list.add(task)
        commit(list)
    }

    /** Remove a tarefa com o [id] informado. */
    fun delete(id: Int) {
        commit(_tasks.value.filterNot { it.id == id })
    }

    private fun commit(list: List<Task>) {
        val ordered = list.sortedWith(compareBy({ it.hour }, { it.minute }))
        _tasks.value = ordered
        persist(ordered)
    }

    private fun persist(list: List<Task>) {
        val array = JSONArray()
        list.forEach { task ->
            array.put(
                JSONObject().apply {
                    put("id", task.id)
                    put("title", task.title)
                    put("category", task.category.name)
                    put("hour", task.hour)
                    put("minute", task.minute)
                    put("enabled", task.enabled)
                }
            )
        }
        prefs.edit { putString(KEY_TASKS, array.toString()) }
    }

    private fun load(): List<Task> {
        val raw = prefs.getString(KEY_TASKS, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            (0 until array.length()).map { i ->
                val obj = array.getJSONObject(i)
                Task(
                    id = obj.getInt("id"),
                    title = obj.getString("title"),
                    category = runCatching {
                        TaskCategory.valueOf(obj.getString("category"))
                    }.getOrDefault(TaskCategory.OUTRO),
                    hour = obj.getInt("hour"),
                    minute = obj.getInt("minute"),
                    enabled = obj.optBoolean("enabled", true)
                )
            }.sortedWith(compareBy({ it.hour }, { it.minute }))
        }.getOrDefault(emptyList())
    }

    companion object {
        private const val PREFS_NAME = "tarefas_prefs"
        private const val KEY_TASKS = "tasks_json"
        private const val KEY_NEXT_ID = "next_id"
    }
}
