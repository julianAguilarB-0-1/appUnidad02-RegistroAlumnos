package com.example.appunidad02

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var bottomNavigationView: BottomNavigationView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        iniciarComponentes()
        if(savedInstanceState == null){
            cambiarFrame(InicioFragment())
        }
        eventosClick()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.statusBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }
    }

    public fun cambiarFrame(frag: Fragment){
        supportFragmentManager.beginTransaction().
        replace(R.id.frmContenedor, frag).commit()
    }
    private fun iniciarComponentes(){
        bottomNavigationView = findViewById(R.id.btnNavegador)
    }

    public fun eventosClick(){
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.btnInicio -> {
                    cambiarFrame(InicioFragment())
                    true
                }
                R.id.btnAcerca -> {
                    cambiarFrame(AcercadeFragment())
                    true
                }
                R.id.btnAlumno -> {
                    cambiarFrame(AlumnoFragment())
                    true
                }
                R.id.btnLista -> {
                    cambiarFrame(ListaFragment())
                    true
                }
                R.id.btnSalir -> {
                    cambiarFrame(SalirFragment())
                    true
                }
                else -> false
            }
        }
    }}