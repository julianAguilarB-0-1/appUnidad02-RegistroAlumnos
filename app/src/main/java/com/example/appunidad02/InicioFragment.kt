package com.example.appunidad02

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.example.appunidad02.ADO.Alumno
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.gson.Gson
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

class InicioFragment : Fragment() {

    private lateinit var btnScannerButton: Button

    private val barcode = registerForActivityResult(ScanContract()) { result ->
        if (result.contents != null) {
            mostrarInformaciónQR(result.contents)
        } else {
            Toast.makeText(
                requireContext(),
                "El scanner fue cancelado",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_inicio, container, false)
        iniciarComponentes(view)
        eventosClick()
        return view
    }

    private fun iniciarComponentes(view: View) {
        btnScannerButton = view.findViewById(R.id.btnEscanearQr)
    }

    private fun eventosClick() {
        btnScannerButton.setOnClickListener {
            val opciones = ScanOptions()
            opciones.setDesiredBarcodeFormats(ScanOptions.QR_CODE)
            opciones.setPrompt("Escanear QR Alumno")
            opciones.setCameraId(0)
            opciones.setBeepEnabled(true)
            opciones.setOrientationLocked(false)

            barcode.launch(opciones)
        }
    }

    private fun mostrarInformaciónQR(jsonString: String) {
        try {
            val gson = Gson()
            val informacionAlumno = gson.fromJson(jsonString, Alumno::class.java)

            if (!informacionAlumno.matricula.isNullOrEmpty()) {
                irAlumnoFragment(informacionAlumno)
            } else {
                Toast.makeText(
                    requireContext(),
                    "No se encontró información",
                    Toast.LENGTH_SHORT
                ).show()
            }
        } catch (e: Exception) {
            Toast.makeText(
                requireContext(),
                "Error al leer QR",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun irAlumnoFragment(alumno: Alumno) {
        val fragmentAlumno = AlumnoFragment()

        val bundle = Bundle().apply {
            putSerializable("miAlumno", alumno)
        }

        fragmentAlumno.arguments = bundle

        val bottomNav =
            requireActivity().findViewById<BottomNavigationView>(R.id.btnNavegador)

        bottomNav.menu.findItem(R.id.btnAlumno).isChecked = true

        parentFragmentManager.beginTransaction()
            .replace(R.id.frmContenedor, fragmentAlumno)
            .addToBackStack(null)
            .commit()

        Toast.makeText(
            requireContext(),
            "Datos cargados en formulario",
            Toast.LENGTH_SHORT
        ).show()
    }
}