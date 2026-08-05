package com.example.appunidad02

import android.app.Application
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.appunidad02.ADO.AlumnoDB
import com.example.appunidad02.APIADO.Sincroniza
import com.example.appunidad02.APIADO.SincronizarWorked

class Aplicacion : Application() {
    lateinit var sincroniza : Sincroniza
    val db = AlumnoDB(this)

    override fun onCreate() {
        super.onCreate()
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val request = OneTimeWorkRequestBuilder<SincronizarWorked>()
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build()
            ).build()
        WorkManager.getInstance(this).enqueue(request)

    }


}