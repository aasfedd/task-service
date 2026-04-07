package ru.chern.task.repository

import reactor.core.publisher.Mono
import ru.chern.task.dto.TaskStatus
import ru.chern.task.model.Task

interface TaskRepository {

    fun save(taskModel : Task) : Mono<Task>

    fun getAllTasks(status: TaskStatus?, size: Int, page: Int) : Mono<List<Task>>

    fun getCountOfTasks(status: TaskStatus?) : Mono<Long>

    fun getTaskById(id: Long) : Mono<Task>

    fun deleteTaskById(id:Long) : Mono<Void>

    fun updateTaskStatusById(id: Long, newStatus: TaskStatus) : Mono<Task>

}