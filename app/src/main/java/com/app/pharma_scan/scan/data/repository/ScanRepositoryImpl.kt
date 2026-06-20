package com.app.pharma_scan.scan.data.repository

import com.app.pharma_scan.core.network.NetworkMonitor
import com.app.pharma_scan.core.network.safeApiCall
import com.app.pharma_scan.core.result.Result
import com.app.pharma_scan.core.result.map
import com.app.pharma_scan.scan.data.remote.ScanApiService
import com.app.pharma_scan.scan.data.remote.ScanRequest
import com.app.pharma_scan.scan.data.remote.toDomain
import com.app.pharma_scan.scan.domain.model.AnalysisResult
import com.app.pharma_scan.scan.domain.repository.ScanRepository
import javax.inject.Inject

class ScanRepositoryImpl @Inject constructor(
    private val api: ScanApiService,
    private val networkMonitor: NetworkMonitor
) : ScanRepository {

    override suspend fun analyzePrescription(rawText: String): Result<AnalysisResult> =
        safeApiCall(networkMonitor) {
            api.analyzePrescription(ScanRequest(rawText))
        }.map { it.toDomain() }
}