package com.example.appunidad02.APIADO

import android.util.Log
import com.example.appunidad02.ADO.Alumno
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class ApiService {

    companion object {
        private val client = OkHttpClient.Builder()
            .connectTimeout(5, unit = TimeUnit.SECONDS)
            .readTimeout(5, unit = TimeUnit.SECONDS)
            .writeTimeout(5, unit = TimeUnit.SECONDS)
            .build()

        private const val URL = "https://julianvegaa.duckdns.org/"
        private val retrofit = Retrofit.Builder()
            .baseUrl(URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        private val api = retrofit.create(ApiAdo::class.java)
    }

    suspend fun insertarAlumno(alumno: Alumno): Long {
        try {
            val response = api.insertar(alumno)
            if (response.isSuccessful) {
                val respuesta = response.body()
                if (respuesta != null) {
                    return respuesta.id
                }
            }

        } catch (e: Exception) {
            e.printStackTrace()
            Log.e("API", e.message.toString())
        }
        return 0

    }

    suspend fun actualizar(alumno: Alumno): Int {
        try {

            val response = api.actualizar(alumno)
            if (response.isSuccessful) {
                val respuesta = response.body()
                if (respuesta != null) {
                    return respuesta.registroActualizado
                }
            }

        } catch (e: Exception) {
            e.printStackTrace()
            Log.e("API Actualizar", e.message.toString())
        }
        return 0


    }

    suspend fun borrarAlumno(matricula: String): Int {
        return try {
            val response = api.eliminar(matricula)
            if (response.isSuccessful) {
                response.body()?.registrosBorrados ?: 0
            } else {
                0
            }
        } catch (e: Exception) {
            Log.e("API", "Error al borrar " + matricula, e)

            0
        }
    }

    suspend fun borrarTodos(): Int {

        return try {
            val response = api.eliminarTodos()
            if (response.isSuccessful) {
                response.body()?.registrosBorrados ?: 0
            } else {
                0
            }
        } catch (e: Exception) {
            Log.e("API", "Error al borrar todos", e)
            0
        }
    }

}
