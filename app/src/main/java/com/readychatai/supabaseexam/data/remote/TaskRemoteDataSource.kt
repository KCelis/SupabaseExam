package com.readychatai.supabaseexam.data.remote

import com.readychatai.supabaseexam.data.model.TaskDto
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import javax.inject.Inject

class TaskRemoteDataSource @Inject constructor(
    private val supabaseClient: SupabaseClient
) {
    suspend fun getTasks(userId: String): List<TaskDto> {
        return supabaseClient.postgrest.from("tasks")
            .select(columns = Columns.ALL) {
                filter {
                    eq("user_id", userId)
                }
            }
            .decodeList<TaskDto>()
    }

    suspend fun createTask(task: TaskDto): TaskDto {
        return supabaseClient.postgrest.from("tasks")
            .insert(task) {
                select()
            }
            .decodeSingle<TaskDto>()
    }

    suspend fun updateTask(task: TaskDto): TaskDto {
        return supabaseClient.postgrest.from("tasks")
            .update(task) {
                filter {
                    eq("id", task.id)
                }
                select()
            }
            .decodeSingle<TaskDto>()
    }

    suspend fun deleteTask(taskId: String) {
        supabaseClient.postgrest.from("tasks")
            .delete {
                filter {
                    eq("id", taskId)
                }
            }
    }
}
