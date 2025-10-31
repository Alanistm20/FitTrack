package edu.com.cibertec.fittrack.data.remote

import okhttp3.Credentials  //crea la autenticacion para el login basico
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit //convierte funciones kotlin en peiticionaes http
import retrofit2.converter.gson.GsonConverterFactory //json a kotlin

object RemoteModule {
//objeto singleton, solo existe una instancia.
    fun api(
        baseUrl: String,
        user: String,
        pass: String
    ): HabitApi { //interfaz retrofit
        // Interceptor para logs de red
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        // Interceptor de autenticación básica, permiten modificar cada peticion antes de envairla
        val authInterceptor = okhttp3.Interceptor { chain ->
            val credentials = Credentials.basic(user, pass)
            val newRequest = chain.request().newBuilder()
                .addHeader("Authorization", credentials)
                .build()
            chain.proceed(newRequest)
        }

        val client = OkHttpClient.Builder() //motor que retrofit utilizara para todaslas solicitudes
            .addInterceptor(logging)
            .addInterceptor(authInterceptor)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        return retrofit.create(HabitApi::class.java)
    }
}
