package com.app.pharma_scan.scan.domain.repository

import com.app.pharma_scan.core.result.Result
import com.app.pharma_scan.scan.domain.model.AnalysisResult

interface ScanRepository {
    suspend fun analyzePrescription(rawText: String): Result<AnalysisResult>
}