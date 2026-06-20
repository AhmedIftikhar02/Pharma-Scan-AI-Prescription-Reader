package com.app.pharma_scan.scan.data.remote

import com.app.pharma_scan.scan.domain.model.AnalysisResult
import com.app.pharma_scan.scan.domain.model.Medicine

fun ScanResponse.toDomain(): AnalysisResult = AnalysisResult(
    status = status,
    totalMedicinesFound = meta.totalMedicinesFound,
    processingTimeMs = meta.processingTimeMs,
    prescribedMedicines = prescribedMedicines.map { it.toDomain() }
)

fun PrescribedMedicine.toDomain(): Medicine = Medicine(
    medicineName = medicineName,
    originalOcrToken = originalOcrToken,
    confidenceScore = confidenceScore,
    unverifiedEntity = unverifiedEntity,
    dosage = dosage.value,
    isDosagePredicted = dosage.isPredicted,
    frequencyStandardCode = frequency.standardCode,
    frequencyOriginalCode = frequency.originalCode,
    suggestedTriggerTimes = frequency.suggestedTriggerTimes
)