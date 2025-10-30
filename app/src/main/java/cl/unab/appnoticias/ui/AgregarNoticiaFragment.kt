package cl.unab.appnoticias.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import cl.unab.appnoticias.R
import cl.unab.appnoticias.data.model.Noticia
import cl.unab.appnoticias.databinding.FragmentAgregarNoticiaBinding

class AgregarNoticiaFragment : Fragment() {

    private var _binding: FragmentAgregarNoticiaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NoticiaViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAgregarNoticiaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGuardar.setOnClickListener {
            val titulo = binding.etTitulo.text.toString()
            val descripcion = binding.etDescripcion.text.toString()
            val fuente = binding.etFuente.text.toString()

            if (titulo.isBlank() || descripcion.isBlank() || fuente.isBlank()) {
                Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val idNuevo = (viewModel.noticias.value?.size ?: 0) + 1

            val nuevaNoticia = Noticia(
                id = idNuevo,
                titulo = titulo,
                descripcion = descripcion,
                fuente_url = fuente
            )

            viewModel.agregarNoticia(nuevaNoticia)
            Toast.makeText(requireContext(), "Noticia agregada", Toast.LENGTH_SHORT).show()

            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}