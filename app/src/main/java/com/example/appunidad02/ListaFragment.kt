package com.example.appunidad02

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaFragment : Fragment() {

    private lateinit var btnAgregarAlumno: FloatingActionButton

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
    }
}