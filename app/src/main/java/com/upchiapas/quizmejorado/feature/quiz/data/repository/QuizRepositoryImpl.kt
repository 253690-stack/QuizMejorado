package com.upchiapas.quizmejorado.feature.quiz.data.repository

import com.upchiapas.quizmejorado.feature.quiz.data.source.QuizLocalDataSource
import com.upchiapas.quizmejorado.feature.quiz.domain.model.Pregunta
import com.upchiapas.quizmejorado.feature.quiz.domain.repository.QuizRepository
import kotlinx.coroutines.flow.Flow

class QuizRepositoryImpl(
    private val localDataSource: QuizLocalDataSource
) : QuizRepository {
    override fun obtenerPreguntas(): Flow<List<Pregunta>> = localDataSource.getTodasLasPreguntas()
    override suspend fun agregarPregunta(pregunta: Pregunta) = localDataSource.guardarNuevaPregunta(pregunta)
}