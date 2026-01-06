package com.readychatai.supabaseexam.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TaskDto(
    @SerialName("id")
    val id: String = "",
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String,
    @SerialName("is_completed")
    val isCompleted: Boolean = false,
    @SerialName("user_id")
    val userId: String,
    @SerialName("created_at")
    val createdAt: String = ""
)
