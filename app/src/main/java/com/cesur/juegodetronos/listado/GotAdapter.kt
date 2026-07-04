package com.cesur.juegodetronos.listado

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.cesur.juegodetronos.R
import com.cesur.juegodetronos.databinding.CeldaPersonajeBinding

class GotAdapter(val listado: ArrayList<Personaje>) : RecyclerView.Adapter<VistaCelda>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VistaCelda {
        val contexto = parent.context
        val inflater = LayoutInflater.from(contexto)
        val binding = CeldaPersonajeBinding.inflate(inflater, parent, false)
        val objetoVistCelda = VistaCelda(binding)
        return objetoVistCelda
    }

    override fun getItemCount(): Int {
        return listado.size
    }

    override fun onBindViewHolder(holder: VistaCelda, position: Int) {
        val personaje = listado[position]
        holder.binding.tvNombreHolder.text = personaje.fullName
        Glide.with(holder.itemView).load(personaje.imageUrl).into(holder.binding.ivFotoHolder)

        val stark = R.drawable.stark
        val lannister = R.drawable.lannister
        val targaryen = R.drawable.targaryen
        val baratheon = R.drawable.baratheon
        val greyjoy = R.drawable.greyjoy
        val tyrell = R.drawable.tyrell
        val default = R.drawable.juego_tronos

        if (personaje.family == "House Stark"){
            Glide.with(holder.itemView).load(stark).into(holder.binding.ivEscudo)
        } else if (personaje.family == "House Lannister"){
            Glide.with(holder.itemView).load(lannister).into(holder.binding.ivEscudo)
        } else if (personaje.family == "House Targaryen"){
            Glide.with(holder.itemView).load(targaryen).into(holder.binding.ivEscudo)
        } else if (personaje.family == "House Baratheon"){
            Glide.with(holder.itemView).load(baratheon).into(holder.binding.ivEscudo)
        }else if (personaje.family == "House Greyjoy"){
            Glide.with(holder.itemView).load(greyjoy).into(holder.binding.ivEscudo)
        }else if (personaje.family == "House Tyrell"){
            Glide.with(holder.itemView).load(tyrell).into(holder.binding.ivEscudo)
        } else {
            Glide.with(holder.itemView).load(default).into(holder.binding.ivEscudo)
        }
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            Toast.makeText(context, "Mostrando la información de " + personaje.fullName, Toast.LENGTH_SHORT).show()
            val bundle = bundleOf("personaje" to personaje)
            it.findNavController().navigate(R.id.action_listadoFragment_to_personaDetalleFragment, bundle)
        }
    }
    fun addItem(personaje: Personaje){
        listado.add(personaje)
        notifyDataSetChanged()
    }
    fun clearAll(personaje: Personaje){
        listado.clear()
        notifyDataSetChanged()
    }
}