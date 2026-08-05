package com.example.appunidad02.APIADO

data class Respuesta(
    val mensaje:String,
    val id:Long=0,
    val registrosBorrados: Int=0,
    val registroActualizado: Int=0
)
