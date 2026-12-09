package com.upchiapas.quizmejorado.feature.quiz.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.upchiapas.quizmejorado.feature.quiz.presentation.state.QuizUiState

@Composable
fun QuizScreen(
    uiState: QuizUiState,
    onRespuestaSeleccionada: (Int) -> Unit,
    onReiniciar: () -> Unit,
    onMostrarFormulario: () -> Unit,
    onCancelarFormulario: () -> Unit,
    onEnunciadoChange: (String) -> Unit,
    onOpcion1Change: (String) -> Unit,
    onOpcion2Change: (String) -> Unit,
    onOpcion3Change: (String) -> Unit,
    onOpcion4Change: (String) -> Unit,
    onGuardarPregunta: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (uiState.mostrandoFormulario) {
            FormularioNuevaPregunta(
                enunciado = uiState.nuevoEnunciado,
                onEnunciadoChange = onEnunciadoChange,
                opc1 = uiState.opcion1,
                onOpc1Change = onOpcion1Change,
                opc2 = uiState.opcion2,
                onOpc2Change = onOpcion2Change,
                opc3 = uiState.opcion3,
                onOpc3Change = onOpcion3Change,
                opc4 = uiState.opcion4,
                onOpc4Change = onOpcion4Change,
                errorMensaje = uiState.errorFormulario,
                onCancelar = onCancelarFormulario,
                onGuardar = onGuardarPregunta
            )
        } else if (uiState.quizTerminado) {
            Text(
                text = "¡Quiz Finalizado!",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Tu Puntaje Final: ${uiState.puntaje}",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = onReiniciar) { Text("Volver a Jugar") }
                OutlinedButton(onClick = onMostrarFormulario) { Text("Nueva Pregunta") }
            }
        } else if (uiState.preguntas.isNotEmpty()) {
            val preguntaActual = uiState.preguntas[uiState.indiceActual]

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Pregunta ${uiState.indiceActual + 1} de ${uiState.preguntas.size}")
                Button(onClick = onMostrarFormulario) { Text("Agregar Pregunta") }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text(preguntaActual.enunciado, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(24.dp))

            preguntaActual.opciones.forEachIndexed { index, opcion ->
                Button(
                    onClick = { onRespuestaSeleccionada(index) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Text(opcion)
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text("Puntaje actual: ${uiState.puntaje}")
        }
    }
}

@Composable
fun FormularioNuevaPregunta(
    enunciado: String,
    onEnunciadoChange: (String) -> Unit,
    opc1: String,
    onOpc1Change: (String) -> Unit,
    opc2: String,
    onOpc2Change: (String) -> Unit,
    opc3: String,
    onOpc3Change: (String) -> Unit,
    opc4: String,
    onOpc4Change: (String) -> Unit,
    errorMensaje: String?,
    onCancelar: () -> Unit,
    onGuardar: () -> Unit
) {
    Text("Agregar Nueva Pregunta", style = MaterialTheme.typography.headlineSmall)
    Spacer(modifier = Modifier.height(16.dp))

    OutlinedTextField(
        value = enunciado,
        onValueChange = onEnunciadoChange,
        label = { Text("Pregunta") },
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = opc1,
        onValueChange = onOpc1Change,
        label = { Text("Opción 1") },
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = opc2,
        onValueChange = onOpc2Change,
        label = { Text("Opción 2") },
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = opc3,
        onValueChange = onOpc3Change,
        label = { Text("Opción 3") },
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = opc4,
        onValueChange = onOpc4Change,
        label = { Text("Opción 4") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(8.dp))
    Text("Pon la respuesta correcta en la primera opción", style = MaterialTheme.typography.bodySmall)

    if (errorMensaje != null) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = errorMensaje,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodySmall
        )
    }

    Spacer(modifier = Modifier.height(16.dp))

    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        OutlinedButton(onClick = onCancelar) { Text("Cancelar") }
        Button(onClick = onGuardar) { Text("Guardar") }
    }
}