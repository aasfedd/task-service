package ru.chern.task.service

import reactor.core.publisher.Mono
import ru.chern.task.dto.TaskStatus
import ru.chern.task.dto.input.CreateTaskRequest
import ru.chern.task.dto.input.GetAllTasksRequest
import ru.chern.task.dto.input.TaskStatusDto
import ru.chern.task.dto.output.AllTasksRequest
import ru.chern.task.dto.output.TaskDto

interface TaskService {

    fun createTask(request: CreateTaskRequest) : Mono<TaskDto>

    fun getAllTasks(request: GetAllTasksRequest) : Mono<AllTasksRequest>

    fun getTaskById(id: Long) : Mono<TaskDto>

    fun deleteTaskById(id: Long) : Mono<Void>

    fun updateTaskStatusById(id: Long, newStatus: TaskStatusDto) : Mono<TaskDto>

}