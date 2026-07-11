package com.example.appunidad02

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.appunidad02.ADO.Alumno

class DbAdapter(
    private val context: Context,
    private var listAlumno: ArrayList<Alumno>
) : RecyclerView.Adapter<DbAdapter.ViewHolder>(), View.OnClickListener, Filterable {

    val inflater: LayoutInflater = LayoutInflater.from(context)
    var listener: View.OnClickListener? = null
    var listaAlumCompleta: ArrayList<Alumno> = ArrayList(listAlumno)

    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): ViewHolder {
        val view = inflater.inflate(R.layout.alumno_item, p0, false)
        view.setOnClickListener(this)
        return ViewHolder(view)
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNombre: TextView = itemView.findViewById(R.id.txtNombre)
        val txtmatricula: TextView = itemView.findViewById(R.id.txtMatricula)
        val txtDomicilio: TextView = itemView.findViewById(R.id.txtDomicilio)
        val txtEspecialidad: TextView = itemView.findViewById(R.id.txtCarrera)
        val imgAlumno: ImageView = itemView.findViewById(R.id.imgAlumno)
    }

    override fun onBindViewHolder(
        p0: ViewHolder,
        p1: Int
    ) {
        val alumno = listAlumno[p1]
        p0.txtNombre.text = alumno.nombre
        p0.txtDomicilio.text = alumno.domicilio
        p0.txtmatricula.text = alumno.matricula
        p0.txtEspecialidad.text = alumno.especialidad

        if (!alumno.foto.isNullOrEmpty()) {
            Glide.with(context)
                .load(alumno.foto)
                .circleCrop()
                .placeholder(R.drawable.outline_alumnos)
                .error(R.drawable.outline_alumnos)
                .into(p0.imgAlumno)
        } else {
            p0.imgAlumno.setImageResource(R.drawable.outline_alumnos)
        }
    }

    override fun getItemCount(): Int {
        return listAlumno.size
    }

    override fun onClick(p0: View?) {
        listener?.onClick(p0)
    }

    override fun getFilter(): Filter? {
        TODO("Not yet implemented")
    }

    fun getAlumno(pos: Int): Alumno {
        return listAlumno[pos]
    }

    fun actualizarLista(lista: ArrayList<Alumno>) {
        listAlumno = lista
        listaAlumCompleta = ArrayList(lista)
        notifyDataSetChanged()
    }
}