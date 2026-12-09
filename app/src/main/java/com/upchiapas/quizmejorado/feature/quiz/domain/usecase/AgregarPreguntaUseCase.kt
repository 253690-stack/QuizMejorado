package com.upchiapas.quizmejorado.feature.quiz.domain.usecase

import com.upchiapas.quizmejorado.feature.quiz.domain.model.Pregunta
import com.upchiapas.quizmejorado.feature.quiz.domain.repository.QuizRepository

class AgregarPreguntaUseCase(
    private val repository: QuizRepository
) {
    suspend operator fun invoke(enunciado: String, opciones: List<String>, indiceCorrecta: Int): Boolean {
        val enunciadoLimpio = enunciado.trim()
        val opcionesLimpias = opciones.map { it.trim() }.filter { it.isNotBlank() }

        if (enunciadoLimpio.isBlank() || opcionesLimpias.size < 2) return false
        if (indiceCorrecta !in opcionesLimpias.indices) return false

        repository.agregarPregunta(
            Pregunta(
                enunciado = enunciadoLimpio,
                opciones = opcionesLimpias,
                respuestaCorrecta = indiceCorrecta
            )
        )
        return true
    }
}