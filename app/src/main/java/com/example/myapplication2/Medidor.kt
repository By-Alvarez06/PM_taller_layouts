package com.example.myapplication2

// 1. MODELO DE DATOS
// Esta clase representa un único registro de un medidor en la base de datos.
data class Medidor(
    val id: Int = 0,
    val codigo: String,
    val consumo: String,
    val barrio: String,
    val latitud: String,
    val longitud: String,
    val fecha: String
)
