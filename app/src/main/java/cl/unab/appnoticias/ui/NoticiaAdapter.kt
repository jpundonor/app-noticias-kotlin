package cl.unab.appnoticias.ui

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import cl.unab.appnoticias.data.model.Noticia
import cl.unab.appnoticias.databinding.ItemNoticiaBinding

class NoticiaAdapter(
    private var lista: List<Noticia>,
    private val onEditar: (Noticia) -> Unit,
    private val onEliminar: (Noticia) -> Unit
) : RecyclerView.Adapter<NoticiaAdapter.NoticiaViewHolder>() {

    class NoticiaViewHolder(val binding: ItemNoticiaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val binding = ItemNoticiaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoticiaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticia = lista[position]
        with(holder.binding) {
            holder.binding.tvTitulo.text = noticia.titulo
            holder.binding.tvDescripcion.text = noticia.descripcion
            holder.binding.tvFuente.text = noticia.fuente_url

            btnEditar.setOnClickListener { onEditar(noticia) }
            btnEliminar.setOnClickListener { onEliminar(noticia) }
        }

    }

    override fun getItemCount(): Int = lista.size

    fun actualizarNoticias(nuevasNoticias: List<Noticia>) {
        lista = nuevasNoticias
        notifyDataSetChanged()
    }
}