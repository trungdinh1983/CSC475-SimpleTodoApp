package com.student.simpletodoapp.data

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TodoStorage(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("todo_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveTodos(todos: List<Todo>) {
        val json = gson.toJson(todos)
        sharedPreferences.edit()
            .putString("todos_list", json)
            .apply()
    }

    fun loadTodos(): List<Todo> {
        val json = sharedPreferences.getString("todos_list", null)
        return if (json != null) {
            val type = object : TypeToken<List<Todo>>() {}.type
            gson.fromJson(json, type)
        } else {
            emptyList()
        }
    }
}