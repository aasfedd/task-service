package ru.chern.task.repository.impl

import java.time.LocalDateTime
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.r2dbc.core.bind
import org.springframework.stereotype.Repository
import reactor.core.publisher.Mono
import ru.chern.task.dto.TaskStatus
import ru.chern.task.exception.util.NoEntityException
import ru.chern.task.model.Task
import ru.chern.task.repository.TaskRepository
import ru.chern.task.repository.sql.TaskSql.DELETE_TASK_BY_ID
import ru.chern.task.repository.sql.TaskSql.INSERT_INTO_TASK
import ru.chern.task.repository.sql.TaskSql.SELECT_COUNT_OF_TASKS
import ru.chern.task.repository.sql.TaskSql.SELECT_FILTERED_AND_PAGED_TASKS
import ru.chern.task.repository.sql.TaskSql.SELECT_TASK_BY_ID
import ru.chern.task.repository.sql.TaskSql.UPDATE_TASK_STATUS_BY_ID

@Repository
class TaskRepositoryImpl(private val r2dbcEntityTemplate: R2dbcEntityTemplate) : TaskRepository {

    override fun save(taskModel: Task): Mono<Task> =
        r2dbcEntityTemplate.databaseClient
            .sql(INSERT_INTO_TASK)
            .bind("id", taskModel.id)
            .bind("title", taskModel.title)
            .bind("description", taskModel.description)
            .bind("status", taskModel.status.name)
            .bind("createdAt", taskModel.createdAt)
            .bind("updatedAt", taskModel.updatedAt)
            .fetch()
            .one()
            .map { mapToTask(it) }

    override fun getAllTasks(status: TaskStatus?, size: Int, page: Int): Mono<List<Task>> =
        r2dbcEntityTemplate.databaseClient
            .sql(SELECT_FILTERED_AND_PAGED_TASKS)
            .bind("size", size)
            .bind("startsFrom", size * (page-1))
            .bind("status", status?.name)
            .fetch()
            .all()
            .map { mapToTask(it) }
            .collectList()

    override fun getCountOfTasks(status: TaskStatus?) : Mono<Long> =
        r2dbcEntityTemplate.databaseClient
            .sql(SELECT_COUNT_OF_TASKS)
            .bind("status", status?.name)
            .fetch()
            .one()
            .map { it["count"] as Long }

    override fun getTaskById(id: Long): Mono<Task> =
        r2dbcEntityTemplate.databaseClient
            .sql(SELECT_TASK_BY_ID)
            .bind("id", id)
            .fetch()
            .one()
            .switchIfEmpty(Mono.error(NoEntityException("There's no task with id = $id")))
            .map { mapToTask(it) }

    override fun deleteTaskById(id: Long): Mono<Void> =
        r2dbcEntityTemplate.databaseClient
            .sql(DELETE_TASK_BY_ID)
            .bind("id", id)
            .fetch()
            .rowsUpdated()
            .then()

    override fun updateTaskStatusById(id: Long, newStatus: TaskStatus): Mono<Task> =
        r2dbcEntityTemplate.databaseClient
            .sql(UPDATE_TASK_STATUS_BY_ID)
            .bind("id", id)
            .bind("newStatus", newStatus.name)
            .bind("now", LocalDateTime.now())
            .fetch()
            .first()
            .switchIfEmpty(Mono.error(NoEntityException("There's no task with id = $id")))
            .map{ mapToTask(it) }





    private fun mapToTask(row: Map<String, Any>): Task =
        Task(
            id = row["id"] as Long,
            title = row["title"] as String,
            description = row["description"] as String?,
            status = TaskStatus.valueOf(row["status"] as String),
            createdAt = (row["created_at"] as java.time.LocalDateTime),
            updatedAt = (row["updated_at"] as java.time.LocalDateTime)
        )

}
