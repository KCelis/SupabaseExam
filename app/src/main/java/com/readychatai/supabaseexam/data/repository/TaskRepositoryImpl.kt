package com.readychatai.supabaseexam.data.repository

import com.readychatai.supabaseexam.data.model.TaskDto
import com.readychatai.supabaseexam.data.model.toDomain
import com.readychatai.supabaseexam.data.remote.AuthRemoteDataSource
import com.readychatai.supabaseexam.data.remote.TaskRemoteDataSource
import com.readychatai.supabaseexam.domain.model.Result
import com.readychatai.supabaseexam.domain.model.Task
import com.readychatai.supabaseexam.domain.repository.TaskRepository
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskRemoteDataSource: TaskRemoteDataSource,
    private val authRemoteDataSource: AuthRemoteDataSource
) : TaskRepository {

    override suspend fun getTasks(): Result<List<Task>> {
        return try {
            val userId = authRemoteDataSource.getCurrentUserId()
                ?: return Result.Error("Sesión expirada. Por favor inicia sesión nuevamente")
            val tasks = taskRemoteDataSource.getTasks(userId)
            Result.Success(tasks.map { it.toDomain() })
        } catch (e: Exception) {
            val errorMessage = when {
                e.message?.contains("network", ignoreCase = true) == true ->
                    "Error de conexión. Verifica tu internet"
                e.message?.contains("timeout", ignoreCase = true) == true ->
                    "La operación tardó demasiado. Intenta de nuevo"
                else -> "Error al cargar las tareas. Intenta de nuevo"
            }
            Result.Error(errorMessage)
        }
    }

    override suspend fun createTask(title: String, description: String): Result<Task> {
        return try {
            val userId = authRemoteDataSource.getCurrentUserId()
                ?: return Result.Error("Sesión expirada. Por favor inicia sesión nuevamente")
            val taskDto = TaskDto(
                title = title,
                description = description,
                userId = userId
            )
            val createdTask = taskRemoteDataSource.createTask(taskDto)
            Result.Success(createdTask.toDomain())
        } catch (e: Exception) {
            val errorMessage = when {
                e.message?.contains("network", ignoreCase = true) == true ->
                    "Error de conexión. Verifica tu internet"
                else -> "Error al crear la tarea. Intenta de nuevo"
            }
            Result.Error(errorMessage)
        }
    }

    override suspend fun updateTask(task: Task): Result<Task> {
        return try {
            val taskDto = TaskDto(
                id = task.id,
                title = task.title,
                description = task.description,
                isCompleted = task.isCompleted,
                userId = task.userId,
                createdAt = task.createdAt
            )
            val updatedTask = taskRemoteDataSource.updateTask(taskDto)
            Result.Success(updatedTask.toDomain())
        } catch (e: Exception) {
            val errorMessage = when {
                e.message?.contains("network", ignoreCase = true) == true ->
                    "Error de conexión. Verifica tu internet"
                e.message?.contains("not found", ignoreCase = true) == true ->
                    "La tarea no fue encontrada"
                else -> "Error al actualizar la tarea. Intenta de nuevo"
            }
            Result.Error(errorMessage)
        }
    }

    override suspend fun deleteTask(taskId: String): Result<Unit> {
        return try {
            taskRemoteDataSource.deleteTask(taskId)
            Result.Success(Unit)
        } catch (e: Exception) {
            val errorMessage = when {
                e.message?.contains("network", ignoreCase = true) == true ->
                    "Error de conexión. Verifica tu internet"
                e.message?.contains("not found", ignoreCase = true) == true ->
                    "La tarea no fue encontrada"
                else -> "Error al eliminar la tarea. Intenta de nuevo"
            }
            Result.Error(errorMessage)
        }
    }
}
