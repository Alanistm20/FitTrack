package edu.com.cibertec.fittrack.data.remote

import retrofit2.http.*

data class HabitDto( //estructura que viaja entre android-intellijid
    val id: String?,
    val name: String,
    val type: String,
    val target: Double?,
    val unit: String?
)

interface HabitApi { //estas anotaciones le dicen a retrofit que tipo de peticion ejecutar
    @GET("api/habits/android") // android recibe la lista de habitos
    suspend fun list(): List<HabitDto>

    @POST("api/habits") // se crea el habito
    suspend fun create(@Body body: HabitDto): HabitDto

    @PUT("api/habits/{id}") //para editar
    suspend fun update(@Path("id") id: String, @Body body: HabitDto): HabitDto

    @DELETE("api/habits/{id}") //para eliminar
    suspend fun delete(@Path("id") id: String)
}
