package edu.com.cibertec.fittrack.data.local
import androidx.room.* //room es una libreria oficial de android(creador google), para guardar datos localmente en el tlefono de una forma simple y con poco codigo
@Dao //puente entre el codigo kotlin y la bd
interface HabitDao {
    @Query("SELECT * FROM habits ORDER BY name") //para escribir consultas sql
    suspend fun list(): List<HabitEntity>


    @Insert(onConflict = OnConflictStrategy.REPLACE) //para insertar registros
    suspend fun upsert(vararg items: HabitEntity)


    @Query("DELETE FROM habits WHERE id = :id")
    suspend fun deleteById(id: String)
}