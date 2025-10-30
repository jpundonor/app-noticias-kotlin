package cl.unab.appnoticias.data.repository

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import cl.unab.appnoticias.data.model.Noticia
import cl.unab.appnoticias.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class NoticiaRepository {

    private val _noticias = MutableLiveData<List<Noticia>>()
    val noticias: LiveData<List<Noticia>> get() = _noticias

    suspend fun fetchNoticias() {
        withContext(Dispatchers.IO){
            try {
                val response = RetrofitClient.instance.getNoticias()
                if (response.isSuccessful){
                    _noticias.postValue(response.body())
                    println(response.body())
                } else {
                    _noticias.postValue(emptyList())
                }
            } catch (e: Exception){
                _noticias.postValue(emptyList())
            }
        }
    }

    suspend fun agregarNoticia(noticia: Noticia) {
        withContext(Dispatchers.IO) {
            try {
                val response = RetrofitClient.instance.postNoticia(noticia)
                if (response.isSuccessful) fetchNoticias()
            } catch (_: Exception) {}
        }
    }


    suspend fun eliminarNoticia(id: Int) {
        withContext(Dispatchers.IO) {
            try {
                val response = RetrofitClient.instance.deleteNoticia(id)
                if(response.isSuccessful) fetchNoticias()
            } catch (_: Exception) {}
        }
    }

    suspend fun editarNoticia(id: Int, noticia: Noticia) {
        withContext(Dispatchers.IO) {
            try {
                val response = RetrofitClient.instance.updateNoticia(id, noticia)
                if (response.isSuccessful) fetchNoticias()
            } catch (_: Exception) {}
        }
    }

}