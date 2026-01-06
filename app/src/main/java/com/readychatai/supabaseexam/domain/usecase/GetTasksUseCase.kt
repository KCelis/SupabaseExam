package com.readychatai.supabaseexam.domain.usecase

import com.readychatai.supabaseexam.domain.repository.TaskRepository
import javax.inject.Inject

class GetTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke() = taskRepository.getTasks()
}
