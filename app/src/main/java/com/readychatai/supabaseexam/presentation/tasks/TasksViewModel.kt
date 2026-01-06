package com.readychatai.supabaseexam.presentation.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.readychatai.supabaseexam.domain.model.Result
import com.readychatai.supabaseexam.domain.model.Task
import com.readychatai.supabaseexam.domain.usecase.CreateTaskUseCase
import com.readychatai.supabaseexam.domain.usecase.DeleteTaskUseCase
import com.readychatai.supabaseexam.domain.usecase.GetTasksUseCase
import com.readychatai.supabaseexam.domain.usecase.SignOutUseCase
import com.readychatai.supabaseexam.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasksViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val createTaskUseCase: CreateTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val signOutUseCase: SignOutUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(TasksState())
    val state = _state.asStateFlow()

    init {
        loadTasks()
    }

    fun onTitleChange(title: String) {
        _state.update { it.copy(title = title) }
    }

    fun onDescriptionChange(description: String) {
        _state.update { it.copy(description = description) }
    }

    fun onEditTaskSelected(task: Task) {
        _state.update {
            it.copy(
                selectedTask = task,
                title = task.title,
                description = task.description,
                showDialog = true
            )
        }
    }

    fun onAddTaskClick() {
        _state.update {
            it.copy(
                selectedTask = null,
                title = "",
                description = "",
                showDialog = true
            )
        }
    }

    fun onDismissDialog() {
        _state.update {
            it.copy(
                showDialog = false,
                selectedTask = null,
                title = "",
                description = ""
            )
        }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }

    fun createTask() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            when (val result = createTaskUseCase(state.value.title, state.value.description)) {
                is Result.Success -> {
                    loadTasks()
                    onDismissDialog()
                }
                is Result.Error -> {
                    _state.update { it.copy(isLoading = false, errorMessage = result.message) }
                }
                Result.Loading -> {}
            }
        }
    }

    fun updateTask() {
        viewModelScope.launch {
            val task = state.value.selectedTask ?: return@launch
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            val updatedTask = task.copy(
                title = state.value.title,
                description = state.value.description
            )
            when (val result = updateTaskUseCase(updatedTask)) {
                is Result.Success -> {
                    loadTasks()
                    onDismissDialog()
                }
                is Result.Error -> {
                    _state.update { it.copy(isLoading = false, errorMessage = result.message) }
                }
                Result.Loading -> {}
            }
        }
    }

    fun toggleTaskComplete(task: Task) {
        viewModelScope.launch {
            val updatedTask = task.copy(isCompleted = !task.isCompleted)
            when (val result = updateTaskUseCase(updatedTask)) {
                is Result.Success -> loadTasks()
                is Result.Error -> _state.update { it.copy(errorMessage = result.message) }
                Result.Loading -> {}
            }
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            when (val result = deleteTaskUseCase(taskId)) {
                is Result.Success -> loadTasks()
                is Result.Error -> _state.update { it.copy(errorMessage = result.message) }
                Result.Loading -> {}
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            signOutUseCase()
            _state.update { it.copy(isSignedOut = true) }
        }
    }

    private fun loadTasks() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            when (val result = getTasksUseCase()) {
                is Result.Success -> {
                    _state.update { it.copy(tasks = result.data, isLoading = false) }
                }
                is Result.Error -> {
                    _state.update { it.copy(isLoading = false, errorMessage = result.message) }
                }
                Result.Loading -> {}
            }
        }
    }
}

data class TasksState(
    val tasks: List<Task> = emptyList(),
    val title: String = "",
    val description: String = "",
    val isLoading: Boolean = false,
    val showDialog: Boolean = false,
    val selectedTask: Task? = null,
    val isSignedOut: Boolean = false,
    val errorMessage: String? = null
)
