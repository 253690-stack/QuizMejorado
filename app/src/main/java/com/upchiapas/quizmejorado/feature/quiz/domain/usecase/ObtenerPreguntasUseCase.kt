package com.upchiapas.quizmejorado.feature.quiz.domain.usecase

import com.upchiapas.quizmejorado.feature.quiz.domain.model.Pregunta
import com.upchiapas.quizmejorado.feature.quiz.domain.repository.QuizRepository
import kotlinx.coroutines.flow.Flow

class ObtenerPreguntasUseCase(
    private val repository: QuizRepository
) {
    operator fun invoke(): Flow<List<Pregunta>> = repository.obtenerPreguntas()
}