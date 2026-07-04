package com.cesur.juegodetronos

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cesur.juegodetronos.databinding.FragmentListadoBinding
import com.cesur.juegodetronos.listado.GotAdapter
import com.cesur.juegodetronos.listado.Personaje
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ListadoFragment : Fragment() {

    private var _binding: FragmentListadoBinding? = null
    private val binding get() = _binding!!
    private lateinit var listaPersonajes: ArrayList<Personaje>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Crea un listado de personajes
        listaPersonajes = getMainPersonajes()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentListadoBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Crea layoutmanager y adaptador y los asigna al RecyclerView
        val layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerView.layoutManager = layoutManager
        val adapter = GotAdapter(listaPersonajes)
        binding.recyclerView.adapter = adapter

        binding.btnAdd.setOnClickListener {
            if (getPersonajeRandom() != null){
                adapter.addItem(getPersonajeRandom()!!)
            } else {
                Toast.makeText(requireContext(), "No se ha creado el personaje", Toast.LENGTH_SHORT).show()
            }
        }
        binding.btnDelete.setOnClickListener {
            adapter.clearAll(getPersonajeRandom()!!)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    /**
     * Devuelve un personaje aleatorio de la lista
     * @return un objeto personaje
     */
    fun getPersonajeRandom(): Personaje? {
        val listado = getTodosPersonajes().filter { it.id > 15 }
        return listado.random()
    }

    /**
     * Obtiene los 16 personajes principales de juego de tronos
     * @return un ArrayList con los personajes
     */
    fun getMainPersonajes(): ArrayList<Personaje> {
        return getTodosPersonajes().take(16) as ArrayList<Personaje>
    }

    /**
     * Obtiene todos los personajes de juego de tronos
     * @return un ArrayList con los personajes
     */
    fun getTodosPersonajes(): ArrayList<Personaje> {
        val jsonString = readJsonFromAssets(requireContext(), "juego_tronos.json")
        val typeToken =
            TypeToken.getParameterized(ArrayList::class.java, Personaje::class.java).type
        val myList = Gson().fromJson<ArrayList<Personaje>>(jsonString, typeToken)
        return myList
    }

    /**
     * Lee un fichero json desde la carpeta assets
     * @param context contexto de la aplicación
     * @param fileName nombre del fichero
     * @return un String con el contenido del fichero
     */
    private fun readJsonFromAssets(context: Context, fileName: String): String {
        return context.assets.open(fileName).bufferedReader().use { it.readText() }
    }
}