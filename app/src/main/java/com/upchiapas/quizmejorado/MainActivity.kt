package com.upchiapas.quizmejorado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.upchiapas.quizmejorado.feature.quiz.di.QuizViewModelFactory
import com.upchiapas.quizmejorado.feature.quiz.presentation.screen.QuizScreen
import com.upchiapas.quizmejorado.feature.quiz.presentation.viewmodel.QuizViewModel
import com.upchiapas.quizmejorado.ui.theme.QuizMejoradoTheme

class MainActivity : ComponentActivity() {

    // ENSAMBLAJE (Dependency Injection Manual)
    private val quizViewModel: QuizViewModel by viewModels { QuizViewModelFactory(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizMejoradoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        // RECOLECCIÓN DEL ESTADO INMUTABLE
                        val uiState by quizViewModel.uiState.collectAsStateWithLifecycle()

                        QuizScreen(
                            uiState = uiState,
                            onRespuestaSeleccionada = { index -> quizViewModel.verificarRespuesta(index) },
                            onReiniciar = { quizViewModel.reiniciarQuiz() },
                            onMostrarFormulario = { quizViewModel.alternarFormulario(true) },
                            onCancelarFormulario = { quizViewModel.alternarFormulario(false) },
                            onEnunciadoChange = { quizViewModel.onEnunciadoChange(it) },
                            onOpcion1Change = { quizViewModel.onOpcion1Change(it) },
                            onOpcion2Change = { quizViewModel.onOpcion2Change(it) },
                            onOpcion3Change = { quizViewModel.onOpcion3Change(it) },
                            onOpcion4Change = { quizViewModel.onOpcion4Change(it) },
                            onGuardarPregunta = { quizViewModel.guardarPregunta() }
                        )
                    }
                }
            }
        }
    }
}