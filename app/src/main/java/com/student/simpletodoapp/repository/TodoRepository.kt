package com.student.simpletodoapp.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.student.simpletodoapp.data.Todo
import com.student.simpletodoapp.data.TodoStorage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepository(private val todoStorage: TodoStorage) {
    private val _allTodos = MutableLiveData<List<Todo>>()
    val allTodos: LiveData<List<Todo>> = _allTodos

    private var todoList = mutableListOf<Todo>()
    private var nextId = 1

    init {
        loadTodos()
    }

    suspend fun insert(todo: Todo) = withContext(Dispatchers.IO) {
        val newTodo = todo.copy(id = nextId++)
        todoList.add(newTodo)
        saveTodos()
        _allTodos.postValue(todoList.toList())
    }

    suspend fun update(todo: Todo) = withContext(Dispatchers.IO) {
        val index = todoList.indexOfFirst { it.id == todo.id }
        if (index != -1) {
            todoList[index] = todo
            saveTodos()
            _allTodos.postValue(todoList.toList())
        }
    }

    suspend fun delete(todo: Todo) = withContext(Dispatchers.IO) {
        todoList.removeIf { it.id == todo.id }
        saveTodos()
        _allTodos.postValue(todoList.toList())
    }

    private fun loadTodos() {
        val loadedTodos = todoStorage.loadTodos()
        todoList.clear()
        todoList.addAll(loadedTodos)
        nextId = if (todoList.isNotEmpty()) todoList.maxOf { it.id } + 1 else 1
        _allTodos.value = todoList.toList()
    }

    private fun saveTodos() {
        todoStorage.saveTodos(todoList)
    }
}