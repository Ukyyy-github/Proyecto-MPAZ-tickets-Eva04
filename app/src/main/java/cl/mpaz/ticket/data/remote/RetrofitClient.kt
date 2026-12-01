package cl.mpaz.ticket.data.remote

import java.util.concurrent.TimeUnit
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Crea los servicios Retrofit. Cada servicio tiene su propia URL base.
object RetrofitClient {

    // Microservicio propio: IP de tu PC en la red Wi-Fi (el celu no puede usar localhost).
    // En el emulador de Android Studio sería http://10.0.2.2:8080/
    private const val URL_MICROSERVICIO = "http://192.168.100.134:8080/"

    private val http = OkHttpClient.Builder()
        .connectTimeout(4, TimeUnit.SECONDS) // si el servidor está apagado, no deja la app colgada
        .readTimeout(8, TimeUnit.SECONDS)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    private fun retrofit(baseUrl: String): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(http)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // API externa (terceros)
    val climaApi: ClimaApi by lazy {
        retrofit("https://api.open-meteo.com/").create(ClimaApi::class.java)
    }

    // Microservicio propio (Spring Boot)
    val ticketApi: TicketApi by lazy {
        retrofit(URL_MICROSERVICIO).create(TicketApi::class.java)
    }
}