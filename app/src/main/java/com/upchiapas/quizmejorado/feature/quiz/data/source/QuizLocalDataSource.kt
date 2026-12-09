package com.upchiapas.quizmejorado.feature.quiz.data.source

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.upchiapas.quizmejorado.feature.quiz.domain.model.Pregunta
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore by preferencesDataStore(name = "quiz_mejorado_prefs")

class QuizLocalDataSource(private val context: Context) {

    private val PREGUNTAS_KEY = stringPreferencesKey("preguntas_json")

    private val preguntasIniciales = listOf(
        Pregunta(
            "¿Qué lenguaje usamos en Android?",
            listOf("Java", "Kotlin", "Python", "C++"),
            1
        ),
        Pregunta(
            "¿Qué patrón separa la UI de los datos?",
            listOf("MVC", "MVVM", "MVP", "Monolito"),
            1
        )
    )

    fun getTodasLasPreguntas(): Flow<List<Pregunta>> {
        return context.dataStore.data.map { preferences ->
            val jsonString = preferences[PREGUNTAS_KEY]
            if (jsonString.isNullOrBlank()) {
                preguntasIniciales
            } else {
                deserializarPreguntas(jsonString)
            }
        }
    }

    suspend fun guardarNuevaPregunta(pregunta: Pregunta) {
        context.dataStore.edit { preferences ->
            val jsonActual = preferences[PREGUNTAS_KEY]
            val listaActual = if (jsonActual.isNullOrBlank()) {
                preguntasIniciales.toMutableList()
            } else {
                deserializarPreguntas(jsonActual).toMutableList()
            }
            listaActual.add(pregunta)
            preferences[PREGUNTAS_KEY] = serializarPreguntas(listaActual)
        }
    }

    private fun serializarPreguntas(lista: List<Pregunta>): String {
        val jsonArray = JSONArray()
        lista.forEach { pregunta ->
            val obj = JSONObject().apply {
                put("enunciado", pregunta.enunciado)
                put("opciones", JSONArray(pregunta.opciones))
                put("respuestaCorrecta", pregunta.respuestaCorrecta)
            }
            jsonArray.put(obj)
        }
        return jsonArray.toString()
    }

    private fun deserializarPreguntas(json: String): List<Pregunta> {
        val jsonArray = JSONArray(json)
        val resultado = mutableListOf<Pregunta>()
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val opcionesJson = obj.getJSONArray("opciones")
            val opciones = List(opcionesJson.length()) { idx -> opcionesJson.getString(idx) }
            resultado.add(
                Pregunta(
                    enunciado = obj.getString("enunciado"),
                    opciones = opciones,
                    respuestaCorrecta = obj.getInt("respuestaCorrecta")
                )
            )
        }
        return resultado
    }
}