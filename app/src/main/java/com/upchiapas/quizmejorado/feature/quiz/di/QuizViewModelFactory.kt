package com.upchiapas.quizmejorado.feature.quiz.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.upchiapas.quizmejorado.feature.quiz.data.repository.QuizRepositoryImpl
import com.upchiapas.quizmejorado.feature.quiz.data.source.QuizLocalDataSource
import com.upchiapas.quizmejorado.feature.quiz.domain.usecase.AgregarPreguntaUseCase
import com.upchiapas.quizmejorado.feature.quiz.domain.usecase.ObtenerPreguntasUseCase
import com.upchiapas.quizmejorado.feature.quiz.presentation.viewmodel.QuizViewModel

class QuizViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            val dataSource = QuizLocalDataSource(context.applicationContext)
            val repository = QuizRepositoryImpl(dataSource)
            @Suppress("UNCHECKED_CAST")
            return QuizViewModel(
                ObtenerPreguntasUseCase(repository),
                AgregarPreguntaUseCase(repository)
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}