package com.example.appunidad02

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class AlumnoFragment : Fragment() {

    private lateinit var imgAlumno : ImageView
    private lateinit var imgQR : ImageView
    private lateinit var edtMatricula : TextInputEditText
    private lateinit var btnBuscar : MaterialButton
    private lateinit var edtNombre : TextInputEditText
    private lateinit var edtDomicilio : TextInputEditText
    private lateinit var spnEspecialidad: Spinner

    private lateinit var btnGuardar : MaterialButton
    private lateinit var btnLimpiar : MaterialButton
    private lateinit var btnCerrar : MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_alumno, container, false)
        iniciarComponentes(view)


        return view
    }

    private fun iniciarComponentes(view : View){
        imgAlumno =view.findViewById<ImageView>(R.id.imgAlumno)
        imgQR =view.findViewById<ImageView>(R.id.imgQR)
        edtMatricula=view.findViewById<TextInputEditText>(R.id.edtMatricula)
        btnBuscar=view.findViewById<MaterialButton>(R.id.btnBuscar)
        edtNombre =view.findViewById<TextInputEditText>(R.id.edtNombre)
        edtDomicilio =view.findViewById<TextInputEditText>(R.id.edtDomicilio)
        spnEspecialidad= view.findViewById<Spinner>(R.id.spnEspecialidad)

        btnGuardar =view.findViewById<MaterialButton>(R.id.btnGuardar)
        btnLimpiar =view.findViewById<MaterialButton>(R.id.btnCerrar)
        btnCerrar =view.findViewById<MaterialButton>(R.id.btnCancelar)

        // Llenar Spinner
        val adapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.strEspecialidades,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnEspecialidad.adapter = adapter

        btnGuardar.setOnClickListener { validarGuardar() }
        btnLimpiar.setOnClickListener { limpiarFormulario() }
        botonCerrar()
    }

    private fun validarGuardar() {
        if (edtMatricula.text.isNullOrEmpty() ||
            edtNombre.text.isNullOrEmpty() ||
            edtDomicilio.text.isNullOrEmpty()) {
            Toast.makeText(context, "Todos los datos son requeridos", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "Datos guardados exitosamente", Toast.LENGTH_SHORT).show()
        }
    }


    private fun limpiarFormulario() {
        edtMatricula.text = null
        edtNombre.text = null
        edtDomicilio.text = null
        spnEspecialidad.setSelection(0)
        Toast.makeText(context, "Formulario limpio", Toast.LENGTH_SHORT).show()
    }


    private fun botonCerrar() {
        btnCerrar.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("APP")
                .setMessage("¿Estas seguro que deseas salir? ")
                .setPositiveButton("Aceptar") { _, _ ->
                    requireActivity().finish()
                }
                .setNegativeButton("Cancelar") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }
    }

    }
