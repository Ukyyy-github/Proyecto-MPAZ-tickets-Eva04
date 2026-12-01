package cl.mpaz.ticket.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Crea los servicios Retrofit. Cada servicio tiene su propia URL base.
object RetrofitClient {

    private val http = OkHttpClient.Builder()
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
}