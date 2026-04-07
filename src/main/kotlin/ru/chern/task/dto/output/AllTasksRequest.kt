package ru.chern.task.dto.output

data class AllTasksRequest(
    val content: List<TaskDto>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
    val totalPages: Long
)
