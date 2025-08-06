package com.student.simpletodoapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.student.simpletodoapp.data.Todo
import com.student.simpletodoapp.data.TodoStorage
import com.student.simpletodoapp.repository.TodoRepository
import kotlinx.coroutines.launch

class TodoViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: TodoRepository
    val allTodos: LiveData<List<Todo>>

    init {
        val todoStorage = TodoStorage(application)
        repository = TodoRepository(todoStorage)
        allTodos = repository.allTodos
    }

    fun insert(todo: Todo) = viewModelScope.launch {
        repository.insert(todo)
    }

    fun update(todo: Todo) = viewModelScope.launch {
        repository.update(todo)
    }

    fun delete(todo: Todo) = viewModelScope.launch {
        repository.delete(todo)
    }

    fun toggleComplete(todo: Todo) = viewModelScope.launch {
        val updatedTodo = todo.copy(isCompleted = !todo.isCompleted)
        repository.update(updatedTodo)
    }
}