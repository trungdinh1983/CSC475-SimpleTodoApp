package com.student.simpletodoapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.student.simpletodoapp.data.Todo

class MainActivity : AppCompatActivity() {

    private lateinit var todoViewModel: TodoViewModel
    private lateinit var adapter: TodoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize ViewModel
        todoViewModel = ViewModelProvider(this)[TodoViewModel::class.java]

        // Setup RecyclerView
        setupRecyclerView()

        // Setup Add Button
        findViewById<FloatingActionButton>(R.id.buttonAdd).setOnClickListener {
            showAddDialog()
        }

        // Observe todos
        todoViewModel.allTodos.observe(this) { todos ->
            adapter.submitList(todos)
        }
    }

    private fun setupRecyclerView() {
        adapter = TodoAdapter(
            onToggleClick = { todo ->
                todoViewModel.toggleComplete(todo)
            },
            onDeleteClick = { todo ->
                todoViewModel.delete(todo)
                Toast.makeText(this, "Todo deleted", Toast.LENGTH_SHORT).show()
            }
        )

        findViewById<RecyclerView>(R.id.recyclerView).apply {
            this.adapter = this@MainActivity.adapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }

    private fun showAddDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Add New Todo")

        val input = EditText(this)
        input.hint = "Enter todo title"
        builder.setView(input)

        builder.setPositiveButton("Add") { _, _ ->
            val title = input.text.toString().trim()
            if (title.isNotEmpty()) {
                val todo = Todo(title = title)
                todoViewModel.insert(todo)
                Toast.makeText(this, "Todo added!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show()
            }
        }

        builder.setNegativeButton("Cancel", null)
        builder.show()
    }
}