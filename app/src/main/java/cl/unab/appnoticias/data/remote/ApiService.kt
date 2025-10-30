package cl.unab.appnoticias.data.remote

import cl.unab.appnoticias.data.model.Noticia
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("noticias")
    suspend fun getNoticias(): Response<List<Noticia>>

    @POST("noticias")
    suspend fun postNoticia(@Body noticia: Noticia): Response<Noticia>

    @PUT("noticias/{id}")
    suspend fun updateNoticia(@Path("id") id: Int, @Body noticia: Noticia): Response<Noticia>

    @DELETE("noticias/{id}")
    suspend fun deleteNoticia(@Path("id") id: Int): Response<Unit>

}