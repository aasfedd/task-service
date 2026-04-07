package ru.chern.task.dto.input

import ru.chern.task.dto.TaskStatus

data class GetAllTasksRequest(
    val page: Int,
    val size: Int,
    val status: TaskStatus?
)
