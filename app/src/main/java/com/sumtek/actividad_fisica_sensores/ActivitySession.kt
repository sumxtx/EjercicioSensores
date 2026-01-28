package com.sumtek.actividad_fisica_sensores

import java.util.Date

data class ActivitySession (
    val nombre: String,
    val duration: Int,
    val fecha: Date,
    val tipo: String
)
