package com.example.techsupport.model

import androidx.annotation.DrawableRes
import com.example.techsupport.R

enum class TipoIncidencia(val nombre: String, @param:DrawableRes val imagen: Int) {
    SOFTWARE("Software (Windows, macOS o Linux)", R.drawable.foto_software),
    CONEXION("Conexión / Wi-Fi", R.drawable.foto_conexion),
    PERIFERICO("Periférico (ratón, teclado...)", R.drawable.foto_periferico),
    IMPRESORA("Impresora", R.drawable.foto_impresora),
    PANTALLA_DIGITAL("Pantalla / pizarra digital", R.drawable.foto_pantalla_digital),
    MONITOR("Monitor sin imagen", R.drawable.foto_monitor),
    PROYECTOR("Proyector", R.drawable.foto_proyector);

    override fun toString() = nombre
}
