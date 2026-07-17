package com.example.appunidad02

import android.app.AlertDialog
import android.graphics.Canvas
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ItemTouchHelper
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
        configurarSwipeEliminar()
    }

    private fun configurarSwipeEliminar() {
        val callback = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val pos = viewHolder.adapterPosition
                if (pos == RecyclerView.NO_POSITION) return

                val alumno = adapter.getAlumno(pos)

                AlertDialog.Builder(requireContext())
                    .setTitle("Eliminar alumno")
                    .setMessage("¿Seguro que deseas eliminar a ${alumno.nombre}?")
                    .setCancelable(false)
                    .setPositiveButton("Eliminar") { dialog, _ ->
                        val filasEliminadas = db.eliminarAlumno(alumno)

                        if (filasEliminadas > 0) {
                            adapter.eliminarPosicion(pos)
                            Toast.makeText(
                                requireContext(),
                                "Se eliminó a ${alumno.nombre}",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            // Si algo falló en la BD, se restaura el item visualmente
                            adapter.notifyItemChanged(pos)
                            Toast.makeText(
                                requireContext(),
                                "No se pudo eliminar el registro",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        dialog.dismiss()
                    }
                    .setNegativeButton("Cancelar") { dialog, _ ->
                        // El usuario canceló: se regresa el item a su lugar visualmente
                        adapter.notifyItemChanged(pos)
                        dialog.dismiss()
                    }
                    .show()
            }

            override fun onChildDraw(
                c: Canvas,
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                dX: Float,
                dY: Float,
                actionState: Int,
                isCurrentlyActive: Boolean
            ) {
                val itemView = viewHolder.itemView

                // Fondo rojo que aparece detrás del item al deslizar
                val fondo = ColorDrawable(
                    ContextCompat.getColor(requireContext(), R.color.colorSwipeBD)
                )
                fondo.setBounds(
                    itemView.right + dX.toInt(),
                    itemView.top,
                    itemView.right,
                    itemView.bottom
                )
                fondo.draw(c)

                // Ícono de basura alineado a la derecha
                val icono = ContextCompat.getDrawable(requireContext(), R.drawable.ic_delete)
                icono?.let {
                    val margen = (itemView.height - it.intrinsicHeight) / 2
                    val iconTop = itemView.top + margen
                    val iconBottom = iconTop + it.intrinsicHeight
                    val iconRight = itemView.right - margen
                    val iconLeft = iconRight - it.intrinsicWidth
                    it.setBounds(iconLeft, iconTop, iconRight, iconBottom)
                    it.draw(c)
                }

                super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive)
            }
        }

        ItemTouchHelper(callback).attachToRecyclerView(rcvLista)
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