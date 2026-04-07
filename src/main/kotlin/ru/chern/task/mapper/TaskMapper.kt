package ru.chern.task.mapper

import java.time.LocalDateTime
import kotlin.math.ceil
import org.springframework.data.domain.Page
import org.springframework.stereotype.Component
import ru.chern.task.dto.TaskStatus
import ru.chern.task.dto.input.CreateTaskRequest
import ru.chern.task.dto.input.GetAllTasksRequest
import ru.chern.task.dto.output.AllTasksRequest
import ru.chern.task.dto.output.TaskDto
import ru.chern.task.model.Task

@Component
class TaskMapper {

    fun convertCreateTaskRequestToTask(createTaskRequest: CreateTaskRequest, id : Long) : Task =
        Task(
            id = id,
            title = createTaskRequest.title,
            description = createTaskRequest.description,
            status = TaskStatus.NEW,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now())


    fun convertTaskToTaskDto(taskModel: Task) : TaskDto  =
        TaskDto(
            id = taskModel.id,
            title = taskModel.title,
            description = taskModel.description,
            status = taskModel.status,
            createdAt = taskModel.createdAt,
            updatedAt = taskModel.updatedAt
        )

    fun convertListOfTasksToGetAllTasksRequest(tasks: List<Task>, page: Int, size: Int, totalElements: Long) : AllTasksRequest =
        AllTasksRequest(
            content = tasks.map{convertTaskToTaskDto(it)},
            page = page,
            size = size,
            totalElements = totalElements,
            totalPages = ceil(totalElements.toDouble()/size).toLong()
        )

}