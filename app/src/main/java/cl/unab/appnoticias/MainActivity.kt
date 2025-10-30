package cl.unab.appnoticias

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import cl.unab.appnoticias.data.model.Noticia
import cl.unab.appnoticias.databinding.ActivityMainBinding
import cl.unab.appnoticias.ui.AgregarNoticiaFragment
import cl.unab.appnoticias.ui.EditarNoticiaFragment
import cl.unab.appnoticias.ui.NoticiaAdapter
import cl.unab.appnoticias.ui.NoticiaViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val noticiaViewModel: NoticiaViewModel by viewModels()
    private lateinit var adapter: NoticiaAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        adapter = NoticiaAdapter(emptyList(),
            onEditar = { noticia -> editar(noticia) },
            onEliminar = { noticia -> eliminar(noticia) }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter


        noticiaViewModel.noticias.observe(this) { noticias ->
            if (noticias.isNotEmpty()) {
                adapter.actualizarNoticias(noticias)
            } else {
                Toast.makeText(this, "No se pudieron cargar las noticias", Toast.LENGTH_SHORT).show()
            }
        }

        // Llamar al servicio para obtener las noticias
        noticiaViewModel.obtenerNoticias()


        binding.btnAgregarNoticia.setOnClickListener {
            abrirFragmento(AgregarNoticiaFragment())
        }


    }

    private fun editar(noticia: Noticia) {
        abrirFragmento(EditarNoticiaFragment().apply {
            arguments = bundleOf(
                "id" to noticia.id,
                "titulo" to noticia.titulo,
                "descripcion" to noticia.descripcion,
                "fuente_url" to noticia.fuente_url
            )
        })
    }

    private fun eliminar (noticia: Noticia) {
        noticiaViewModel.eliminarNoticia(noticia.id)
        Toast.makeText(this, "Noticia eliminada", Toast.LENGTH_SHORT).show()
    }

    private fun abrirFragmento(fragment: Fragment) {
        binding.fragmentContainer.visibility = View.VISIBLE
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onBackPressed() {
        if (binding.fragmentContainer.visibility == View.VISIBLE &&
            supportFragmentManager.backStackEntryCount > 0) {
            supportFragmentManager.popBackStack()
            binding.fragmentContainer.visibility = View.GONE
        } else {
            super.onBackPressed()
        }
    }
}