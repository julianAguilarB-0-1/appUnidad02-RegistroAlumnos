package com.example.appunidad02

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.example.appunidad02.ADO.Alumno
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.gson.Gson
import com.journeyapps.barcodescanner.ScanOptions
import com.journeyapps.barcodescanner.ScanContract


class InicioFragment : Fragment() {
    private lateinit var btnScannerButton : Button

    private val barcode = registerForActivityResult(ScanContract()){
        result->
        if(result.contents!=null){
            mostrarInformaciónQR(result.contents)
        }else{
            Toast.makeText(requireContext(),"El scanner fue cancelado",
                Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_inicio, container, false)
        iniciarComponentes(view)
        eventosClick()

        return view
    }

    private fun iniciarComponentes(view: View){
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

    private fun mostrarInformaciónQR(jsonString: String){
        try{
            val gson = Gson()
            val informacionAlumno = gson.fromJson(jsonString, Alumno::class.java)

            if(!informacionAlumno.matricula.isNullOrEmpty()){
                confirmarInfo(informacionAlumno)
            }else{
                Toast.makeText(requireContext(),
                    "No se encontro información",Toast.LENGTH_SHORT).show()
            }
        }
        catch(e:Exception){
            Toast.makeText(requireContext(),
                "Error al leer QR", Toast.LENGTH_SHORT).show()
        }
    }


    private fun confirmarInfo(alumno:Alumno){
        val builer = AlertDialog.Builder(requireContext())
        builer.setTitle("Validar la Información")
        val mensaje = """
            matricula ${alumno.matricula}
            nombre${alumno.nombre}
            domicilio${alumno.domicilio}
            especialidad${alumno.especialidad}
            fot${alumno.foto}
            ¿Deseas cargar los datos?
            """.trimIndent()
        builer.setMessage(mensaje)

        builer.setPositiveButton("Cargar y validar"){
                dialog, _ ->
            Toast.makeText(requireContext(),
                "Todos los datos son correctos",Toast.LENGTH_SHORT).show()
            irAlumnoFragment(alumno)

        }
        builer.setNegativeButton("No es correcto"){
                dialog, _ ->
            Toast.makeText(requireContext(),
                "Todos los datos son incorrectos",Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }
        val dialog = builer.create()
        dialog.show()
    }


    private fun irAlumnoFragment(alumno : Alumno){
        val fragmentAlumno = AlumnoFragment()
        val bundle = Bundle().apply{
            putSerializable("miAlumno", alumno)
        }
        fragmentAlumno.arguments = bundle

        val bottonNav =
            requireActivity().findViewById<BottomNavigationView>(R.id.btnNavegador)

        bottonNav.menu.findItem(R.id.btnAlumno).isChecked = true
        parentFragmentManager.beginTransaction()
            .replace(R.id.frmContenedor,fragmentAlumno)
            .addToBackStack(null)
            .commit()
        Toast.makeText(requireContext(),
            "Datos cargados en formulario",Toast.LENGTH_SHORT).show()
    }

    private fun mostrarInfo(jsonString : String){
        try{
            val gson = Gson()
            val inforAlum = gson.fromJson(jsonString,Alumno::class.java)

            if(!inforAlum.matricula.isNullOrEmpty()){
                //confirMARINFOR(INFOALUMNO)
                irAlumnoFragment(inforAlum)
            }else{
                Toast.makeText(requireContext(),
                    "El codigo no tiene informacion",Toast.LENGTH_SHORT).show()
            }
        } catch(e : Exception){
            Toast.makeText(requireContext(),
                "Surgio un error",Toast.LENGTH_SHORT).show()
        }
    }

}