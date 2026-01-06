package com.readychatai.supabaseexam.domain.model

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val userId: String,
    val createdAt: String
)
