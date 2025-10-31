package edu.com.cibertec.fittrack.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class HabitEntity (
    @PrimaryKey
    val id: String, //id del habito
    val name: String, //nombre del habito
    val type: String,//tipo de habito , coincide con enum
    val target: Double?,
    val unit: String?, //unidad medida
    val updatedAt: Long//momento en que se guardo
)