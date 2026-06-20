package com.app.pharma_scan.scan.data.remote

import com.app.pharma_scan.core.network.NoAuth
import retrofit2.http.Body
import retrofit2.http.POST

interface ScanApiService {
    @NoAuth
    @POST("api/v1/analyze")
    suspend fun analyzePrescription(
        @Body request: ScanRequest
    ): ScanResponse
}