package com.upchiapas.quizmejorado.feature.quiz.domain.model

data class Pregunta(
    val enunciado: String,
    val opciones: List<String>,
    val respuestaCorrecta: Int
)