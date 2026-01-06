package com.readychatai.supabaseexam.domain.usecase

import com.readychatai.supabaseexam.domain.model.Task
import com.readychatai.supabaseexam.domain.repository.TaskRepository
import javax.inject.Inject

class UpdateTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(task: Task) = taskRepository.updateTask(task)
}
