package com.example.highwayxpress.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.highwayxpress.data.remote.ApiService
import com.example.highwayxpress.data.local.SyncDao
import com.example.highwayxpress.data.local.SyncAction
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import okhttp3.RequestBody.Companion.toRequestBody

class SyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val api: ApiService,
    private val syncDao: SyncDao
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result = try {
        val pending = syncDao.pending()
        pending.forEach { action ->
            val body = action.payload.toRequestBody()
            when (action.endpoint) {
                "/orders" -> api.postOrder(body)
                "/cart"   -> api.postCart(body)
                else -> {} // ignore unknown
            }
            syncDao.delete(action)   // remove only after successful POST
        }
        Result.success()
    } catch (e: Exception) {
        Result.retry()
    }
}