package com.example.appunidad02

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.SearchView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appunidad02.ADO.Alumno
import com.example.appunidad02.ADO.AlumnoDB
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaFragment : Fragment() {

    private lateinit var btnAgregarAlumno: FloatingActionButton

    private lateinit var adapter: DbAdapter
    private lateinit var rcvLista: RecyclerView
    private lateinit var listaAlumno: ArrayList<Alumno>
    private lateinit var srv: SearchView
    private lateinit var db: AlumnoDB

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_lista, container, false)

        iniciarComponentes(view)
        eventosClick()

        return view;
    }


    private fun iniciarComponentes(view: View){
        btnAgregarAlumno = view.findViewById(R.id.btnAgregarAlumno)


        rcvLista = view.findViewById(R.id.recId)
        srv = view.findViewById(R.id.srvAlumnos)
        listaAlumno = ArrayList()
        db = AlumnoDB(requireContext())

        rcvLista.layoutManager = LinearLayoutManager(requireContext())
        adapter = DbAdapter(requireContext(), listaAlumno)
        rcvLista.adapter = adapter

        cargarAlumnos()
    }

    private fun cargarAlumnos() {
        db.openDataBase()
        val alumnosDb = db.leerTodos()
        val num: Int = alumnosDb.size
        Toast.makeText(requireContext(), "Cantidad: $num ", Toast.LENGTH_SHORT).show()
        //db.closeDatabase()
        listaAlumno.clear()
        listaAlumno.addAll(alumnosDb)
        adapter.actualizarLista(listaAlumno)
    }

    private fun eventosClick(){
        btnAgregarAlumno.setOnClickListener {

            val fragmentInicio = InicioFragment()
            val bottomNav =
                requireActivity().findViewById<BottomNavigationView>(R.id.btnNavegador)

            bottomNav.menu.findItem(R.id.btnInicio).isChecked = true
            parentFragmentManager.beginTransaction()
                .replace(R.id.frmContenedor, fragmentInicio)
                .addToBackStack(null)
                .commit()
        }



        adapter.setOnClickListener(View.OnClickListener{
            val pos : Int = rcvLista.getChildLayoutPosition(it)

            val alumno : Alumno = adapter.getAlumno(pos)
            val builder = Bundle().apply {
                putSerializable("miAlumno",alumno)
            }
            val alumnoFragment = AlumnoFragment()
            alumnoFragment.arguments = builder
            cambiarFrame(alumnoFragment)

            val boton = requireActivity().findViewById<BottomNavigationView>(R.id.btnNavegador)
            boton.menu.findItem(R.id.btnAlumno).isChecked = true
        })

        srv.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(p0: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(p0: String?): Boolean {
                adapter.filter.filter(p0)
                return true
            }
        })

    }

    fun cambiarFrame(fragment : Fragment){
        parentFragmentManager
            .beginTransaction()
            .replace(R.id.frmContenedor, fragment)
            .addToBackStack(null)
            .commit()
    }


}