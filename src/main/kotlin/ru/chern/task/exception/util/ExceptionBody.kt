package ru.chern.task.exception.util

import org.springframework.http.HttpStatus

data class ExceptionBody(
    val status: HttpStatus,
    val code: Int,
    val title: String,
    val detail: String?
)
