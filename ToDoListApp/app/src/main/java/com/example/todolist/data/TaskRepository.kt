package com.example.todolist.data

import androidx.lifecycle.LiveData

class TaskRepository(private val dao: TaskDao) {
    val allTasks: LiveData<List<Task>> = dao.getAll()
    suspend fun insert(task: Task) = dao.insert(task)
    suspend fun delete(task: Task) = dao.delete(task)
}
