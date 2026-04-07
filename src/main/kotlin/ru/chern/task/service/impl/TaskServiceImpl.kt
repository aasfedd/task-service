package ru.chern.task.service.impl

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import reactor.core.publisher.Mono
import ru.chern.task.dto.TaskStatus
import ru.chern.task.dto.input.CreateTaskRequest
import ru.chern.task.dto.input.GetAllTasksRequest
import ru.chern.task.dto.input.TaskStatusDto
import ru.chern.task.dto.output.AllTasksRequest
import ru.chern.task.dto.output.TaskDto
import ru.chern.task.mapper.TaskMapper
import ru.chern.task.repository.SequenceTaskIdRepository
import ru.chern.task.service.TaskService
import ru.chern.task.repository.TaskRepository

@Service
class TaskServiceImpl(
    val repository: TaskRepository,
    val sequenceTaskIdRepository: SequenceTaskIdRepository,
    val mapper: TaskMapper
) : TaskService {

    @Transactional
    override fun createTask(request: CreateTaskRequest): Mono<TaskDto> =
        sequenceTaskIdRepository.getNextId()
            .map { newId -> mapper.convertCreateTaskRequestToTask(request, newId) }
            .flatMap(repository::save)
            .map(mapper::convertTaskToTaskDto)

    @Transactional
    override fun getAllTasks(request: GetAllTasksRequest): Mono<AllTasksRequest> =
        repository.getCountOfTasks(request.status)
            .flatMap { count ->
                repository.getAllTasks(request.status, request.size, request.page)
                    .map { tasks ->
                        mapper.convertListOfTasksToGetAllTasksRequest(
                            tasks,
                            request.page,
                            request.size,
                            count
                        )
                    }
            }

    @Transactional
    override fun getTaskById(id: Long): Mono<TaskDto> =
        repository.getTaskById(id)
            .map { mapper.convertTaskToTaskDto(it) }

    @Transactional
    override fun deleteTaskById(id: Long): Mono<Void> =
        repository.deleteTaskById(id)

    @Transactional
    override fun updateTaskStatusById(id: Long, newStatus: TaskStatusDto): Mono<TaskDto> =
        repository.updateTaskStatusById(id, newStatus.status)
            .map { mapper.convertTaskToTaskDto(it) }

}
