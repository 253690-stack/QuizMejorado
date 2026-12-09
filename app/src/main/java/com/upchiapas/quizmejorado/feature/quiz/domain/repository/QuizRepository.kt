package com.upchiapas.quizmejorado.feature.quiz.domain.repository

import com.upchiapas.quizmejorado.feature.quiz.domain.model.Pregunta
import kotlinx.coroutines.flow.Flow

interface QuizRepository {
    fun obtenerPreguntas(): Flow<List<Pregunta>>
    suspend fun agregarPregunta(pregunta: Pregunta)
}