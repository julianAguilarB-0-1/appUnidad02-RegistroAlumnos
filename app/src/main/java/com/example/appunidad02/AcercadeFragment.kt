package com.example.appunidad02

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView

import android.widget.Toast
import com.bumptech.glide.Glide
import com.example.appunidad02.ADO.Alumno
import com.google.gson.Gson
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder

class AcercadeFragment : Fragment() {
    private lateinit var  txtMatricula : TextView
    private lateinit var txtNombre: TextView
    private lateinit var txtDomicilio: TextView
    private lateinit var txtEspecialidad : TextView
    private lateinit var imgQr : ImageView
    private lateinit var imgFoto : ImageView
    private lateinit var imgInfo : ImageView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_acercade, container, false)
        iniciarComponentes(view)
        cargarDatos()

        return view
    }

    fun iniciarComponentes(view: View){
        txtMatricula=view.findViewById<TextView>(R.id.txtMatricula)
        txtNombre=view.findViewById<TextView>(R.id.txtNombre)
        txtEspecialidad=view.findViewById<TextView>(R.id.txtEspecialidad)
        txtDomicilio=view.findViewById<TextView>(R.id.txtDomicilio)
        imgFoto=view.findViewById<ImageView>(R.id.imgFoto)
        imgQr=view.findViewById<ImageView>(R.id.imgQR)
        imgInfo=view.findViewById<ImageView>(R.id.imgInfo)

    }

    fun cargarDatos(){
        try{
            val yo = Alumno().apply{
                matricula = resources.getString(R.string.strmatricula)
                nombre =resources.getString(R.string.strnombre)
                domicilio =resources.getString(R.string.strdomicilio)
                especialidad =resources.getString(R.string.strcarrera)
                foto =resources.getString(R.string.strIMG)
            }
            txtMatricula.text="Matricula: ${yo.matricula}"
            txtNombre.text="Nombre: ${yo.nombre}"
            txtEspecialidad.text="Especialidad: ${yo.especialidad}"
            txtDomicilio.text="Domicilio: ${yo.domicilio}"
            //cargar foto de url
            Glide.with(requireContext())
                .load(yo.foto)
                .into(imgFoto)

            Glide.with(requireContext())
                .load(yo.foto)
                .into(imgInfo)

            //convertir objeto a json
            val gson = Gson()
            val jsonString = gson.toJson(yo)
            //realizar el obj en una imagen qr
            val barcodeEncoder = BarcodeEncoder()
            val bitmap = barcodeEncoder.encodeBitmap(jsonString, BarcodeFormat.QR_CODE, 1000, 1000)
            imgQr.setImageBitmap(bitmap)

        } catch(e: Exception){
            e.printStackTrace()
            Toast.makeText(context,"Error generando QR", Toast.LENGTH_SHORT).show()
        }

    }

}
