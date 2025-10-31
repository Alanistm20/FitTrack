package edu.com.cibertec.fittrack.data.local //paquete de la clase

import android.content.Context //acceder a sistema android y crear base local
import androidx.room.Database //anotacion que define la base de datos
import androidx.room.Room //clase principal para construir la bd
import androidx.room.RoomDatabase //clase abstracta que hereda todas las bd room

@Database(
    entities = [HabitEntity::class], //clases que representan
    version = 1,//version de la estructura bd
    exportSchema = false //evita que room guarde un esquema json externo
)
abstract class AppDb : RoomDatabase() { //esta clase no se puede instnaciar directamente

    abstract fun habitDao(): HabitDao //defino el dao(data acces object que usare que contiene las consultas sql

    companion object {
        @Volatile //puede ser usada por distintos hilos
        private var INSTANCE: AppDb? = null //guarda la unica instancia activa de la bd, para que no se cree mas de una

        fun getDatabase(context: Context): AppDb {
            // Si la instancia existe, la devuelve, si no, la crea
            return INSTANCE ?: synchronized(this) { //evita errores por creacion doble simultanea
                val instance = Room.databaseBuilder(//aqui se crea la base dentro de android
                    context.applicationContext, //dura toda la vida de la app
                    AppDb::class.java, //indica que room usara
                    "fittrack.db" //nombre del archivo fisico donde se guardara
                )
                    .fallbackToDestructiveMigration(true) // borra si hay cambios de versión
                    .build() //con esta opcion evitamos errores, borrrara la base vieja y la crea nuevamente
                INSTANCE = instance
                instance
            }
        }
    }
}
