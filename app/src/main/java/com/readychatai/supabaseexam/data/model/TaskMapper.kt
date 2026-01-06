package com.readychatai.supabaseexam.data.model

import com.readychatai.supabaseexam.domain.model.Task

fun TaskDto.toDomain(): Task {
    return Task(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted,
        userId = userId,
        createdAt = createdAt
    )
}

fun Task.toDto(): TaskDto {
    return TaskDto(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted,
        userId = userId,
        createdAt = createdAt
    )
}
