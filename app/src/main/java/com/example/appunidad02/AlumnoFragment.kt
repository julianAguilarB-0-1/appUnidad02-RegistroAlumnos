package com.example.appunidad02

import android.os.Build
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
import com.bumptech.glide.Glide
import com.example.appunidad02.ADO.Alumno
import com.example.appunidad02.ADO.AlumnoDB
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.gson.Gson
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder

class AlumnoFragment : Fragment() {

    private lateinit var db : AlumnoDB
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

    private var matriculaCargada: String? = null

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

    private fun iniciarComponentes(view: View){
        imgAlumno = view.findViewById(R.id.imgAlumno)
        imgQR = view.findViewById(R.id.imgQR)
        edtMatricula = view.findViewById(R.id.edtMatricula)
        btnBuscar = view.findViewById(R.id.btnBuscar)
        edtNombre = view.findViewById(R.id.edtNombre)
        edtDomicilio = view.findViewById(R.id.edtDomicilio)
        spnEspecialidad = view.findViewById(R.id.spnEspecialidad)

        btnGuardar = view.findViewById(R.id.btnGuardar)
        btnLimpiar = view.findViewById(R.id.btnCerrar)
        btnCerrar = view.findViewById(R.id.btnCancelar)

        // Llenar Spinner
        val adapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.strEspecialidades,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnEspecialidad.adapter = adapter

        db = AlumnoDB(requireContext())
        eventosClicks()
        infoFromInicio()
    }

    private fun eventosClicks() {

        btnGuardar.setOnClickListener {
            val matricula = edtMatricula.text.toString().trim()
            val nombre = edtNombre.text.toString().trim()
            val domicilio = edtDomicilio.text.toString().trim()
            val especialidadSeleccionada = spnEspecialidad.selectedItemPosition

            if (matricula.isEmpty() || nombre.isEmpty() || domicilio.isEmpty()) {
                Toast.makeText(requireContext(), "Llene todos los datos para continuar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val alumno = Alumno()
            alumno.nombre = nombre
            alumno.domicilio = domicilio
            alumno.matricula = matricula
            alumno.foto = imgAlumno.tag?.toString() ?: ""
            alumno.status = 0

            if (especialidadSeleccionada != -1 && spnEspecialidad.adapter != null) {
                alumno.especialidad = spnEspecialidad.getItemAtPosition(especialidadSeleccionada).toString()
            } else {
                alumno.especialidad = ""
            }

            val alumnoPrevio = db.buscarAlumno(alumno.matricula)

            val esEdicionValida = alumnoPrevio.id > 0 && matriculaCargada == alumno.matricula

            if (alumnoPrevio.id > 0 && !esEdicionValida) {
                Toast.makeText(
                    requireContext(),
                    "Ya existe un alumno registrado con la matrícula ${alumno.matricula}",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            if (esEdicionValida) {

                alumno.id = alumnoPrevio.id

                val id: Int = db.actualizarAlumno(alumno)

                Toast.makeText(
                    requireContext(),
                    "Se actualizo la informacion del alumno con el ID $id",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val id: Long = db.insertarAlumno(alumno)

                Toast.makeText(
                    requireContext(),
                    "Se guardo el alumno con el ID $id",
                    Toast.LENGTH_SHORT
                ).show()
            }

            matriculaCargada = alumno.matricula
        }

        btnLimpiar.setOnClickListener {
            edtMatricula.text = null
            edtNombre.text = null
            edtDomicilio.text = null
            spnEspecialidad.setSelection(0)

            // limpiar imágenes
            imgAlumno.setImageResource(R.drawable.outline_alumnos)
            imgQR.setImageResource(R.drawable.qr_code)

            matriculaCargada = null

            Toast.makeText(context, "Formulario limpio", Toast.LENGTH_SHORT).show()
        }

        btnBuscar.setOnClickListener {

            val matricula = edtMatricula.text.toString()

            if (matricula.isNullOrEmpty()) {

                Toast.makeText(
                    requireContext(),
                    "Falta capturar la matrícula",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val alumno = db.getAlumno(matricula)

            if (alumno.id > 0) {

                // CAMPOS
                edtMatricula.setText(alumno.matricula)
                edtNombre.setText(alumno.nombre)
                edtDomicilio.setText(alumno.domicilio)

                // SPINNER
                val posicion = (spnEspecialidad.adapter as ArrayAdapter<String>)
                    .getPosition(alumno.especialidad)

                if (posicion != -1) {
                    spnEspecialidad.setSelection(posicion)
                }

                // GUARDAR TAG (IMPORTANTE para tu guardar)
                imgAlumno.tag = alumno.foto

                // IMAGEN
                imgAlumno.tag = alumno.foto
                Glide.with(requireContext())
                    .load(alumno.foto)
                    .error(R.drawable.outline_alumnos)
                    .into(imgAlumno)

                // QR
                val gson = Gson()
                val jsonString = gson.toJson(alumno)

                val barcode = BarcodeEncoder()
                val bitmap = barcode.encodeBitmap(
                    jsonString,
                    BarcodeFormat.QR_CODE,
                    1000,
                    1000
                )

                imgQR.setImageBitmap(bitmap)

                matriculaCargada = alumno.matricula

                Toast.makeText(
                    requireContext(),
                    "Alumno encontrado",
                    Toast.LENGTH_SHORT
                ).show()


            } else {

                Toast.makeText(
                    requireContext(),
                    "Alumno no encontrado",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnCerrar.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("APP")
                .setMessage("¿Estas seguro que deseas salir?")
                .setPositiveButton("Aceptar") { _, _ ->
                    requireActivity().finish()
                }
                .setNegativeButton("Cancelar") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }
    }

    private fun infoFromInicio(){
        val alumno = if(Build.VERSION.SDK_INT>=
            Build.VERSION_CODES.TIRAMISU){
            arguments?.getSerializable("miAlumno", Alumno::class.java)
        }else{
            @Suppress("DEPRECATION")
            arguments?.getSerializable("miAlumno") as? Alumno
        }
        alumno?.let{
            edtMatricula.setText(alumno.matricula)
            edtNombre.setText(alumno.nombre)
            edtDomicilio.setText(alumno.domicilio)
            val posicion = (spnEspecialidad.adapter as
                    ArrayAdapter<String>).getPosition(alumno.especialidad)
            if(posicion!=-1){
                spnEspecialidad.setSelection(posicion)
            }

            //cargar la imagen
            imgAlumno.tag = alumno.foto
            Glide.with(requireContext())
                .load(alumno.foto)
                .error(R.drawable.outline_alumnos)
                .into(imgAlumno)
            //convertir objeto alumno qr
            val gson = Gson()
            val jsonString = gson.toJson(alumno)
            //realizar el obj en una imagen qr
            val barcode = BarcodeEncoder()
            val bitmap = barcode.encodeBitmap(jsonString,BarcodeFormat.QR_CODE, 1000, 1000)
            imgQR.setImageBitmap(bitmap)

            val alumnoEnBD = db.buscarAlumno(alumno.matricula)
            matriculaCargada = if (alumnoEnBD.id > 0) alumnoEnBD.matricula else null
        }
    }

}