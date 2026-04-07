package ru.chern.task.repository.impl

import org.springframework.data.r2dbc.core.R2dbcEntityTemplate
import org.springframework.stereotype.Repository
import reactor.core.publisher.Mono
import ru.chern.task.repository.SequenceTaskIdRepository
import ru.chern.task.repository.sql.SequenceTaskIdSql.SELECT_NEXT_VAL_FROM_SEQUENCE_TASK_ID

@Repository
class SequenceTaskIdRepositoryImpl(private val r2dbcEntityTemplate: R2dbcEntityTemplate) : SequenceTaskIdRepository{
    override fun getNextId(): Mono<Long> =
        r2dbcEntityTemplate.databaseClient
            .sql(SELECT_NEXT_VAL_FROM_SEQUENCE_TASK_ID)
            .fetch()
            .one()
            .mapNotNull { repositoryMap -> repositoryMap["nextval"] as Long }

}