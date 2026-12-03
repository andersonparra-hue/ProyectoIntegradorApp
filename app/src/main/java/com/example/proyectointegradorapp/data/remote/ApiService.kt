package com.example.proyectointegradorapp.data.remote

import com.example.proyectointegradorapp.model.ReportePost
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("posts")
    suspend fun obtenerReportes(): List<ReportePost>

    @POST("posts")
    suspend fun publicarReporte(@Body reporte: ReportePost): ReportePost
}