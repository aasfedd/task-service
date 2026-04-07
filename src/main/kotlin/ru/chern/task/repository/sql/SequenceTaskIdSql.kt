package ru.chern.task.repository.sql

object SequenceTaskIdSql {
    const val SELECT_NEXT_VAL_FROM_SEQUENCE_TASK_ID = """
       SELECT nextval('seq_task_id')
    """;
}