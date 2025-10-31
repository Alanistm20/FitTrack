package edu.com.cibertec.fittrack.data.remote

import okhttp3.Credentials
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.google.gson.GsonBuilder
//retrofit es una libreria cliente http  que se usa para  conectarse a apis web.
object RetrofitClient {

    private const val BASE_URL = "http://10.0.2.2:8080/"
    private const val USERNAME = "admin@fittrack.com"
    private const val PASSWORD = "123456"

    val instance: HabitApi by lazy {

        // Interceptor para logs, mostrara en logcat todas las peticiones y respuestas http
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        // Interceptor para agregar autenticación básica
        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val credentials = Credentials.basic(USERNAME, PASSWORD)
                val request = chain.request().newBuilder()
                    .addHeader("Authorization", credentials)
                    .build()
                chain.proceed(request)
            }
            .addInterceptor(logging)
            .build()

        val gson = GsonBuilder()
            .setLenient()
            .create()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(HabitApi::class.java)
    }
}
