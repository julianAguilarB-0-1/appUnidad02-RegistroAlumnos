package com.example.appunidad02

import android.content.Context
import android.graphics.Color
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

        p0.txtmatricula.setTextColor(
            if(alumno.status==1)Color.GREEN else Color.BLACK
        )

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

    override fun getFilter(): Filter {
        return object : Filter(){
            override fun performFiltering(p0: CharSequence?): FilterResults? {
                println("texto a buscar $p0 ")

                val resultados = FilterResults()
                if(p0.isNullOrEmpty()){
                    resultados.values = ArrayList(listaAlumCompleta)
                    resultados.count = listaAlumCompleta.size
                } else{
                    val query = p0.toString().lowercase().trim()
                    val listaFiltrada= ArrayList<Alumno>()

                    for(alumno in listaAlumCompleta){
                        if(alumno.nombre.lowercase().contains(query) ||
                            alumno.matricula.lowercase().contains(query) ||
                            alumno.especialidad.lowercase().contains(query)){
                            listaFiltrada.add(alumno)
                        }
                    }
                    resultados.values = listaFiltrada
                    resultados.count = listaFiltrada.size
                }
                return resultados
            }

            override fun publishResults(
                p0: CharSequence?,
                p1: FilterResults?
            ) {
                if(p0!=null && p1?.values !=null){
                    listAlumno = p1?.values as kotlin.collections.ArrayList<Alumno>
                    notifyDataSetChanged()
                }

            }
        }
    }

    fun getAlumno(pos: Int): Alumno {
        return listAlumno[pos]
    }

    fun setOnClickListener(listener: View.OnClickListener){
        this.listener = listener
    }

    fun actualizarLista(lista: ArrayList<Alumno>) {
        listAlumno = lista
        listaAlumCompleta = ArrayList(lista)
        notifyDataSetChanged()
    }

    // Elimina el alumno de la posición indicada (lista visible + lista completa del filtro)
    // y devuelve el objeto eliminado, para poder borrarlo también de la base de datos.
    fun eliminarPosicion(pos: Int): Alumno {
        val alumno = listAlumno[pos]
        listAlumno.removeAt(pos)
        listaAlumCompleta.remove(alumno)
        notifyItemRemoved(pos)
        return alumno
    }
}