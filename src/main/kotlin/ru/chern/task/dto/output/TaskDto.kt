package ru.chern.task.dto.output

import com.fasterxml.jackson.annotation.JsonInclude
import java.time.LocalDateTime
import ru.chern.task.dto.TaskStatus

@JsonInclude(JsonInclude.Include.NON_EMPTY)
data class TaskDto(
    val id: Long,
    val title: String,
    val description: String?,
    val status: TaskStatus,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)
