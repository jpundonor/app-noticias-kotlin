package cl.unab.appnoticias.data.model

data class Noticia(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val fuente_url: String
)
