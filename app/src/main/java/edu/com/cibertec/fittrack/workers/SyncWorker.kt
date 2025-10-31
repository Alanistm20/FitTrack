package edu.com.cibertec.fittrack.workers

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import edu.com.cibertec.fittrack.data.local.AppDb
import edu.com.cibertec.fittrack.data.remote.RemoteModule
import edu.com.cibertec.fittrack.data.repo.HabitRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.util.Log

class SyncWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            Log.d("SyncWorker", "🔄 Iniciando sincronización...")

            // ✅ Obtiene la base de datos completa, no el DAO
            val db = AppDb.getDatabase(applicationContext)

            // ✅ Obtiene la API remota (Retrofit)
            val api = RemoteModule.api(
                baseUrl = "https://tu-supabase-url.supabase.co/rest/v1/",
                user = "tu_usuario",
                pass = "tu_contraseña_o_token"
            )


            // ✅ Crea el repositorio con ambos componentes
            val repo = HabitRepository(db, api)

            // 🔁 Ejecuta la sincronización local ↔ remota
            repo.sync()

            Log.d("SyncWorker", "✅ Sincronización completada correctamente.")
            Result.success()
        } catch (e: Exception) {
            Log.e("SyncWorker", "⚠️ Error en la sincronización: ${e.message}", e)
            Result.retry()
        }
    }
}
