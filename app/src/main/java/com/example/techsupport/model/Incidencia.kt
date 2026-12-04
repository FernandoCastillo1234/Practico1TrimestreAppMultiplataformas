package com.example.techsupport.model

import androidx.annotation.DrawableRes
import java.io.Serializable
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class Incidencia(
    val id: Long,
    val titulo: String,
    val equipoAula: String,
    val descripcion: String,
    val fecha: String,
    val hora: String,
    val tipo: TipoIncidencia,
    @param:DrawableRes val imagen: Int = tipo.imagen,
    var resuelta: Boolean = false
) : Serializable {

    fun fechaHora(): LocalDateTime = LocalDateTime.parse("$fecha $hora", FORMATO)

    companion object {
        private val FORMATO: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
    }
}
