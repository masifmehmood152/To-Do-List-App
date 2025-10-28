package com.example.todolist.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.data.AppDatabase
import com.example.todolist.data.Task
import com.example.todolist.data.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.lifecycle.LiveData

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val repo: TaskRepository
    val tasks: LiveData<List<Task>>

    init {
        val dao = AppDatabase.getDatabase(application).taskDao()
        repo = TaskRepository(dao)
        tasks = repo.allTasks
    }

    fun insert(task: Task) = viewModelScope.launch(Dispatchers.IO) { repo.insert(task) }
    fun delete(task: Task) = viewModelScope.launch(Dispatchers.IO) { repo.delete(task) }
}
