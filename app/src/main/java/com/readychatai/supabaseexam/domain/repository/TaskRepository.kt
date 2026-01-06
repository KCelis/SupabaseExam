package com.readychatai.supabaseexam.domain.repository

import com.readychatai.supabaseexam.domain.model.Result
import com.readychatai.supabaseexam.domain.model.Task

interface TaskRepository {
    suspend fun getTasks(): Result<List<Task>>
    suspend fun createTask(title: String, description: String): Result<Task>
    suspend fun updateTask(task: Task): Result<Task>
    suspend fun deleteTask(taskId: String): Result<Unit>
}
