package com.example.appunidad02.APIADO
import com.example.appunidad02.ADO.Alumno
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiAdo {
    // metodo post
    @POST( value = "api/alumnos")
    suspend fun insertar(
        @Body alumno: Alumno
    ): Response<Respuesta>
    @PATCH( value = "api/alumnos")
    suspend fun actualizar(
        @Body alumno: Alumno
    ): Response<Respuesta>

    @DELETE( value = "api/alumnos/{matricula}")
    suspend fun eliminar(
        @Path( value = "matricula") matricula: String
    ): Response<Respuesta>
    @DELETE( value = "api/alumnos")
    suspend fun eliminarTodos(): Response<Respuesta>
}