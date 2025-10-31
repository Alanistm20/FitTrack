package edu.com.cibertec.fittrack.data.repo

import edu.com.cibertec.fittrack.data.local.AppDb
import edu.com.cibertec.fittrack.data.local.HabitEntity
import edu.com.cibertec.fittrack.data.remote.HabitApi
import edu.com.cibertec.fittrack.data.remote.HabitDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.*
//unifica el acceso a los datos
class HabitRepository(
    private val db: AppDb,
    private val api: HabitApi
) {

    // Listar hábitos guardados localmente (Room)
    suspend fun listLocal() = db.habitDao().list()

    // Agregar hábito solo en la base de datos local
    suspend fun addLocal(name: String, type: String, target: Double?, unit: String?) {
        val id = UUID.randomUUID().toString()
        val entity = HabitEntity(
            id = id,
            name = name,
            type = type.uppercase(), // asegurar consistencia con Enum del backend
            target = target,
            unit = unit,
            updatedAt = System.currentTimeMillis()
        )
        db.habitDao().upsert(entity)
    }

    // Agregar hábito en el backend remoto (Spring Boot)
    suspend fun addRemote(name: String, type: String, target: Double?, unit: String?) = withContext(Dispatchers.IO) {
        val nuevo = HabitDto(
            id = null,            // backend genera UUID
            name = name,
            type = type.uppercase(), // Enum válido: WATER, MEAL, WORKOUT, SLEEP
            target = target,
            unit = unit
        )

        try {
            api.create(nuevo) //  POST /api/habits
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    //  Sincronizar datos remotos con la base local
    suspend fun sync() = withContext(Dispatchers.IO) {
        try {
            val remote = api.list()
            val mapped = remote.map { dto ->
                HabitEntity(
                    id = dto.id ?: UUID.randomUUID().toString(),
                    name = dto.name,
                    type = dto.type.uppercase(),
                    target = dto.target,
                    unit = dto.unit,
                    updatedAt = System.currentTimeMillis()
                )
            }
            db.habitDao().upsert(*mapped.toTypedArray())
        } catch (e: Exception) {
            e.printStackTrace() //opcion para mostrar en la consola la informacion del error
        }
    }
}
