package com.example.appunidad02

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button

class SalirFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_salir, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnSalirApp = view.findViewById<Button>(R.id.btnSalirApp)
        btnSalirApp.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Salir")
                .setMessage("¿Seguro que deseas cerrar la aplicación?")
                .setPositiveButton("Sí") { _, _ ->
                    requireActivity().finishAffinity()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}