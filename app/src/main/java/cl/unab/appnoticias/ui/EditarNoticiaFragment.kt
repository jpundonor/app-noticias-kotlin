package cl.unab.appnoticias.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import cl.unab.appnoticias.R
import cl.unab.appnoticias.data.model.Noticia
import cl.unab.appnoticias.databinding.FragmentEditarNoticiaBinding

class EditarNoticiaFragment : Fragment() {

    private var _binding: FragmentEditarNoticiaBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NoticiaViewModel by activityViewModels()

    private var noticiaId: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditarNoticiaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = requireArguments()
        noticiaId = args.getInt("id")
        binding.etTituloEdit.setText(args.getString("titulo"))
        binding.etDescripcionEdit.setText(args.getString("descripcion"))
        binding.etFuenteEdit.setText(args.getString("fuente_url"))

        binding.btnActualizar.setOnClickListener {
            val nuevaNoticia = Noticia(
                id = noticiaId,
                titulo = binding.etTituloEdit.text.toString(),
                descripcion = binding.etDescripcionEdit.text.toString(),
                fuente_url = binding.etFuenteEdit.text.toString()
            )

            viewModel.editarNoticia(id, nuevaNoticia)
            Toast.makeText(requireContext(), "Noticia actualizada", Toast.LENGTH_SHORT).show()
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}