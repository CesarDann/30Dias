package com.example.a30dias.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Cancion(
    @StringRes val titulo: Int,        // Nombre de la canción
    @StringRes val descripcion: Int,   // Breve explicación o reseña
    @DrawableRes val imagen: Int,      // Imagen asociada a la canción
    val numerodia: Int                 // Día correspondiente (1 al 30)
)
