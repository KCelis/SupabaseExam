package com.readychatai.supabaseexam.domain.usecase

import com.readychatai.supabaseexam.domain.model.Result
import com.readychatai.supabaseexam.domain.repository.TaskRepository
import javax.inject.Inject

class CreateTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(title: String, description: String): Result<*> {
        if (title.isBlank()) {
            return Result.Error("Title cannot be empty")
        }
        return taskRepository.createTask(title, description)
    }
}
