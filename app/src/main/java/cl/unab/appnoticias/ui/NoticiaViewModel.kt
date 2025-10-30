package cl.unab.appnoticias.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.unab.appnoticias.data.model.Noticia
import cl.unab.appnoticias.data.repository.NoticiaRepository
import kotlinx.coroutines.launch

class NoticiaViewModel : ViewModel() {

    private val repository = NoticiaRepository()
    val noticias = repository.noticias

    fun obtenerNoticias() {
        viewModelScope.launch {
            repository.fetchNoticias()
        }
    }

    fun agregarNoticia(noticia: Noticia) {
        viewModelScope.launch { repository.agregarNoticia(noticia) }
    }

    fun eliminarNoticia(id: Int) {
        viewModelScope.launch { repository.eliminarNoticia(id) }
    }

    fun editarNoticia(id: Int, noticia: Noticia){
        viewModelScope.launch { repository.editarNoticia(id, noticia) }
    }

}