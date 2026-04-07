package ru.chern.task.repository.sql

object TaskSql {

    const val INSERT_INTO_TASK = """
        INSERT INTO task 
        (id, title, description, status, created_at, updated_at)
        VALUES
        (:id, :title, :description, :status::task_status, :createdAt, :updatedAt)
        RETURNING 
        id, title, description, status, created_at, updated_at
    """

    const val SELECT_COUNT_OF_TASKS = """
    SELECT COUNT(*) as count FROM task
    WHERE status = COALESCE(CAST(:status AS task_status), status)
"""

    const val SELECT_FILTERED_AND_PAGED_TASKS = """
    SELECT id, title, description, status, created_at, updated_at 
    FROM task
    WHERE status = COALESCE(CAST(:status AS task_status), status)
    ORDER BY created_at DESC
    LIMIT :size OFFSET :startsFrom
"""

    const val SELECT_TASK_BY_ID = """
        SELECT id, title, description, status, created_at, updated_at
        FROM task
        WHERE id = :id
    """

    const val DELETE_TASK_BY_ID = """
        DELETE FROM task 
        WHERE id = :id
    """

    const val UPDATE_TASK_STATUS_BY_ID = """
        UPDATE task 
        SET 
            status = :newStatus::task_status, 
            created_at = :now
        WHERE id = :id
        RETURNING 
        id, title, description, status, created_at, updated_at
    """

}