package ru.chern.task.controller

import io.swagger.v3.oas.annotations.Operation
import org.springframework.http.ResponseEntity
import reactor.core.publisher.Mono
import ru.chern.task.dto.input.CreateTaskRequest
import ru.chern.task.dto.input.GetAllTasksRequest
import ru.chern.task.dto.input.TaskStatusDto
import ru.chern.task.dto.output.AllTasksRequest
import ru.chern.task.dto.output.TaskDto

interface TaskController {

    @Operation
    fun createTask(request: CreateTaskRequest): Mono<ResponseEntity<TaskDto>>

    @Operation
    fun getAllTasks(request: GetAllTasksRequest): Mono<ResponseEntity<AllTasksRequest>>

    @Operation
    fun getTaskById(id: Long): Mono<ResponseEntity<TaskDto>>

    @Operation
    fun deleteTaskById(id: Long): Mono<ResponseEntity<Void>>

    @Operation
    fun updateTaskStatus(id: Long, newStatus: TaskStatusDto): Mono<ResponseEntity<TaskDto>>


}