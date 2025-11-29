package com.cesur.juegodetronos

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.cesur.juegodetronos.databinding.FragmentPersonaDetalleBinding
import com.cesur.juegodetronos.listado.Personaje

class PersonaDetalleFragment : Fragment() {

    private var _binding: FragmentPersonaDetalleBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentPersonaDetalleBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val personaje = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requireArguments().getSerializable("personaje", Personaje::class.java)
        } else {
            TODO("VERSION.SDK_INT < TIRAMISU")
        }

        if (personaje != null) {
            rellenaDatos(personaje)
        }
    }

    /**
     * Rellena los datos del personaje en la vista
     * @param pj personaje a mostrar
     */
    private fun rellenaDatos(pj: Personaje) {
        with(binding) {
            muestraEscudo(pj.family)

            tvNombreCompleto.text = pj.fullName
            tvNombre.text = pj.firstName
            tvApellido.text = pj.lastName
            tvFamilia.text = pj.family
            tvTitulo.text = pj.title
            Glide.with(requireContext())
                .load(pj.imageUrl)
                .placeholder(R.drawable.juego_tronos)
                .into(binding.ivFoto)

            (requireActivity() as MainActivity).supportActionBar?.title = pj.fullName
        }
    }

    /**
     * Muestra el escudo correspondiente a la familia
     * @param family nombre de la familia
     */
    private fun muestraEscudo(family: String?) {
        val escudo = when (family) {
            "House Stark" -> R.drawable.stark
            "House Lannister" -> R.drawable.lannister
            "House Targaryen" -> R.drawable.targaryen
            "House Baratheon" -> R.drawable.baratheon
            "House Greyjoy" -> R.drawable.greyjoy
            "House Tyrell" -> R.drawable.tyrell
            else -> R.drawable.juego_tronos
        }
        binding.tvID.setImageResource(escudo)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}