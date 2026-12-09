package com.upchiapas.quizmejorado.feature.quiz.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upchiapas.quizmejorado.feature.quiz.domain.usecase.AgregarPreguntaUseCase
import com.upchiapas.quizmejorado.feature.quiz.domain.usecase.ObtenerPreguntasUseCase
import com.upchiapas.quizmejorado.feature.quiz.presentation.state.QuizUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class QuizViewModel(
    private val obtenerPreguntasUseCase: ObtenerPreguntasUseCase,
    private val agregarPreguntaUseCase: AgregarPreguntaUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    init {
        observarPreguntas()
    }

    private fun observarPreguntas() {
        viewModelScope.launch {
            obtenerPreguntasUseCase().collect { lista ->
                _uiState.update { it.copy(preguntas = lista) }
            }
        }
    }

    fun verificarRespuesta(indiceSeleccionado: Int) {
        val estadoActual = _uiState.value
        if (estadoActual.quizTerminado) return
        val preguntaActual = estadoActual.preguntas.getOrNull(estadoActual.indiceActual) ?: return

        val esCorrecta = indiceSeleccionado == preguntaActual.respuestaCorrecta
        val nuevoPuntaje = if (esCorrecta) estadoActual.puntaje + 10 else estadoActual.puntaje

        if (estadoActual.indiceActual < estadoActual.preguntas.size - 1) {
            _uiState.update {
                it.copy(indiceActual = it.indiceActual + 1, puntaje = nuevoPuntaje)
            }
        } else {
            _uiState.update {
                it.copy(puntaje = nuevoPuntaje, quizTerminado = true)
            }
        }
    }

    fun reiniciarQuiz() {
        _uiState.update { it.copy(indiceActual = 0, puntaje = 0, quizTerminado = false) }
    }

    fun alternarFormulario(mostrar: Boolean) {
        _uiState.update {
            it.copy(
                mostrandoFormulario = mostrar,
                errorFormulario = null,
                nuevoEnunciado = "",
                opcion1 = "",
                opcion2 = "",
                opcion3 = "",
                opcion4 = ""
            )
        }
    }

    fun onEnunciadoChange(valor: String) {
        _uiState.update { it.copy(nuevoEnunciado = valor, errorFormulario = null) }
    }

    fun onOpcion1Change(valor: String) {
        _uiState.update { it.copy(opcion1 = valor, errorFormulario = null) }
    }

    fun onOpcion2Change(valor: String) {
        _uiState.update { it.copy(opcion2 = valor, errorFormulario = null) }
    }

    fun onOpcion3Change(valor: String) {
        _uiState.update { it.copy(opcion3 = valor, errorFormulario = null) }
    }

    fun onOpcion4Change(valor: String) {
        _uiState.update { it.copy(opcion4 = valor, errorFormulario = null) }
    }

    fun guardarPregunta() {
        val estado = _uiState.value
        val opciones = listOf(estado.opcion1, estado.opcion2, estado.opcion3, estado.opcion4)

        viewModelScope.launch {
            val guardada = agregarPreguntaUseCase(estado.nuevoEnunciado, opciones, 0)
            if (guardada) {
                alternarFormulario(false)
            } else {
                _uiState.update {
                    it.copy(errorFormulario = "Escribe la pregunta y al menos 2 opciones válidas")
                }
            }
        }
    }
}