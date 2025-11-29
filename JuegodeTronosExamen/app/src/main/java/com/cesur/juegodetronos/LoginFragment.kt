package com.cesur.juegodetronos

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.net.toUri
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.cesur.juegodetronos.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogin.setOnClickListener {
            val usuario = binding.etUsername.text.toString()
            val contrasenia = binding.etPassword.text.toString()
            comprobarLogin(usuario,contrasenia)
        }

        binding.recuperarContrasenia.setOnClickListener {
            val builder = AlertDialog.Builder(requireContext())
            builder.setTitle("Recordar contraseña")
            builder.setMessage("¿Deseas recordar tu usuario y contraseña? \nSi eliges aceptar, se abrirá un correo electrónico predefinido donde podrás solicitar tus credenciales.")

            builder.setPositiveButton(android.R.string.yes) { dialog, which ->
                val addresses = arrayOf("info@cesurformacion.com")
                val subject = "Solicitud de credenciales"
                val text = "Solicito credenciales para acceder a la aplicación Juego de Tronos. Mi correo electrónico es "
                val intent = Intent(Intent.ACTION_SEND)
                intent.type = "*/*"
                intent.putExtra(Intent.EXTRA_EMAIL, addresses)
                intent.putExtra(Intent.EXTRA_SUBJECT, subject)
                intent.putExtra(Intent.EXTRA_TEXT, text)
                startActivity(intent)
                try {
                    startActivity(intent)
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "No tienes ninguna aplicación para enviar correos",
                        Toast.LENGTH_SHORT).show()
                }
            }
            builder.setNegativeButton(android.R.string.no) { dialog, which ->

            }
            builder.create().show()

        }
    }

    private fun comprobarLogin(user: String, pass : String){
        if (user != "admin"){
            binding.etUsername.error = "Usuario incorrecto"
        }
        if (pass != "admin"){
            binding.etPassword.error = "Contraseña incorrecta"
        } else{
            if (binding.recordar.isChecked){
                val bundle = bundleOf("usuario" to user)
                findNavController().navigate(R.id.action_loginFragment_to_listadoFragment, bundle)
            } else {
                user == null
                pass == null
                findNavController().navigate(R.id.action_loginFragment_to_listadoFragment)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}