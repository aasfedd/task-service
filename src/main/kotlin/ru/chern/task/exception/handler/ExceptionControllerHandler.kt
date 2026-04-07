package ru.chern.task.exception.handler

import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import reactor.core.publisher.Mono
import ru.chern.task.exception.util.ExceptionBody
import ru.chern.task.exception.util.NoEntityException
import ru.chern.task.exception.util.TitleConstants


@RestControllerAdvice
class ExceptionControllerHandler {
    val log: Logger = LoggerFactory.getLogger(ExceptionControllerHandler::class.java)

    @ExceptionHandler(NoEntityException::class)
    fun handleNoEntityException(exception: NoEntityException): Mono<ResponseEntity<ExceptionBody>> {
        log.warn(exception.toString())
        exception.stackTrace.forEach { log.warn(it.toString()) }
        return Mono.just(
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ExceptionBody(
                    HttpStatus.NOT_FOUND,
                    HttpStatus.NOT_FOUND.value(),
                    TitleConstants.BAD_REQUEST,
                    exception.message
                )
            )
        )
    }

    @ExceptionHandler(Exception::class)
    fun handleOtherException(exception: Exception): Mono<ResponseEntity<ExceptionBody>> {
        log.warn(exception.toString())
        exception.stackTrace.forEach { log.warn(it.toString()) }
        return Mono.just(
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ExceptionBody(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    TitleConstants.INTERNAL_SERVER_ERROR,
                    exception.message
                )
            )
        )
    }

}