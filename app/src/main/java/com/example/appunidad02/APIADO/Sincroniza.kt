package com.example.appunidad02.APIADO

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.util.Log
import android.widget.Toast
import com.example.appunidad02.ADO.Alumno
import androidx.lifecycle.lifecycleScope
import com.example.appunidad02.ADO.AlumnoDB
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import okhttp3.internal.applyConnectionSpec
import okhttp3.internal.wait
import kotlin.coroutines.coroutineContext
import kotlin.math.log


class Sincroniza(private val context: Context) {
    private val api = ApiService()
    private val connectivityManager: ConnectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE)
                as ConnectivityManager
    private val callback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) {
            val capabilities =
                connectivityManager.getNetworkCapabilities(network)
            if (capabilities?.hasCapability(
                    NetworkCapabilities.NET_CAPABILITY_VALIDATED
                ) == true
            ) {
                Log.d("RED", "Internet disponible")
                CoroutineScope(context = Dispatchers.IO).launch {
                    sincronizarPendientes()
                }
            }
        }
    }

    fun hayInternet(context: Context): Boolean {

        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE)
                    as ConnectivityManager

        val network = connectivityManager.activeNetwork ?: return false

        val capabilities =
            connectivityManager.getNetworkCapabilities(network) ?: return false

        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                &&
                capabilities.hasCapability(
                    NetworkCapabilities.NET_CAPABILITY_VALIDATED

                )
    }

    suspend fun sincronizarPendientes() {
        val db = AlumnoDB(context)
        db.openDataBase()
        val alummnos: ArrayList<Alumno> = db.leerTodos()
        escibirTodos(alummnos)
    }

    suspend fun agregar(alumno: Alumno): Long {
        var id: Long = 0
        if (hayInternet(context))
            id = api.insertarAlumno(alumno)
        return id
    }

    suspend fun actualizar(alumno: Alumno): Int {
        var canActualizado: Int = 0
        if (hayInternet(context))
            canActualizado = api.actualizar(alumno)
        return canActualizado
    }

    suspend fun borrarAlumno(matricula: String) {
        if (hayInternet(context))
            api.borrarAlumno(matricula)
    }

    suspend fun borrarTodos() {
        val api = ApiService()
        val borr: Int = api.borrarTodos()
    }

    suspend fun escibirTodos(alumno: ArrayList<Alumno>) {
        borrarTodos()

        alumno.forEach {

            val id = api.insertarAlumno(it)
            if (id > 0) {

                val db = AlumnoDB(context)
                db.openDataBase()
                //db.cambiarStatus(id)
                db.closeDatabase()
            }
        }
    }

}
