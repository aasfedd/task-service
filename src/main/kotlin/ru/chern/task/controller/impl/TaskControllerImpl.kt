package ru.chern.task.controller.impl

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono
import ru.chern.task.controller.TaskController
import ru.chern.task.dto.input.CreateTaskRequest
import ru.chern.task.dto.input.GetAllTasksRequest
import ru.chern.task.dto.input.TaskStatusDto
import ru.chern.task.dto.output.AllTasksRequest
import ru.chern.task.dto.output.TaskDto
import ru.chern.task.service.TaskService

@RestController
@RequestMapping("api/tasks")
class TaskControllerImpl(private val taskService: TaskService) : TaskController {


    @PostMapping
    override fun createTask(@RequestBody request: CreateTaskRequest): Mono<ResponseEntity<TaskDto>> =
        taskService.createTask(request).map { ResponseEntity.ok().body(it) }


    @GetMapping
    override fun getAllTasks(@ModelAttribute request: GetAllTasksRequest): Mono<ResponseEntity<AllTasksRequest>> =
        taskService.getAllTasks(request).map { ResponseEntity.ok().body(it) }

    @GetMapping("/{id}")
    override fun getTaskById(@PathVariable id: Long): Mono<ResponseEntity<TaskDto>> =
        taskService.getTaskById(id).map { ResponseEntity.ok().body(it) }

    @DeleteMapping("/{id}")
    override fun deleteTaskById(@PathVariable id: Long): Mono<ResponseEntity<Void>> =
        taskService.deleteTaskById(id).then(Mono.just(ResponseEntity.status(HttpStatus.NO_CONTENT).build()))

    @PatchMapping("/{id}/status")
    override fun updateTaskStatus(
        @PathVariable("id") id: Long,
        @RequestBody newStatus: TaskStatusDto
    ): Mono<ResponseEntity<TaskDto>> =
        taskService.updateTaskStatusById(id, newStatus).map { ResponseEntity.ok().body(it) }

}