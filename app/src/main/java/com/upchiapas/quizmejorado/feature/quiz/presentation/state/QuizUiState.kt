package com.upchiapas.quizmejorado.feature.quiz.presentation.state

import com.upchiapas.quizmejorado.feature.quiz.domain.model.Pregunta

data class QuizUiState(
    val preguntas: List<Pregunta> = emptyList(),
    val indiceActual: Int = 0,
    val puntaje: Int = 0,
    val quizTerminado: Boolean = false,
    val mostrandoFormulario: Boolean = false,
    val errorFormulario: String? = null,
    val nuevoEnunciado: String = "",
    val opcion1: String = "",
    val opcion2: String = "",
    val opcion3: String = "",
    val opcion4: String = ""
)