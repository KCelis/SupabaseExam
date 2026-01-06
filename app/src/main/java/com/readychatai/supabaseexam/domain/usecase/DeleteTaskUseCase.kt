package com.readychatai.supabaseexam.domain.usecase

import com.readychatai.supabaseexam.domain.repository.TaskRepository
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: String) = taskRepository.deleteTask(taskId)
}
