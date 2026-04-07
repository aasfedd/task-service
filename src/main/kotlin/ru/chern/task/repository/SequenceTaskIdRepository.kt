package ru.chern.task.repository

import reactor.core.publisher.Mono

interface SequenceTaskIdRepository {

    fun  getNextId() : Mono<Long>

}