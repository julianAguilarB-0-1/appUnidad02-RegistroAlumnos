package com.example.appunidad02.APIADO

import android.content.Context
import android.content.ContextParams
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class SincronizarWorked (
    context: Context,
    workerParams: WorkerParameters
): CoroutineWorker(context, workerParams){
    override suspend fun doWork(): Result {
        return try{
            val sincroniza = Sincroniza(applicationContext)
            sincroniza.sincronizarPendientes()
            Result.success()
        } catch (e: Exception){
            Result.retry()
        }
    }
}