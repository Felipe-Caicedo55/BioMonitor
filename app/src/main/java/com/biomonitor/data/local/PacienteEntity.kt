
package com.biomonitor.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "pacientes",
    indices = [
        Index(
            value = ["documento"],
            unique = true
        )
    ]
)
data class PacienteEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,

    val documento: String,

    val edad: Int
)
