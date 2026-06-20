package com.app.pharma_scan.scan.domain.model

data class AnalysisResult(
    val status: String,
    val totalMedicinesFound: Int,
    val processingTimeMs: Double,
    val prescribedMedicines: List<Medicine>
)

data class Medicine(
    val medicineName: String,
    val originalOcrToken: String,
    val confidenceScore: Double,
    val unverifiedEntity: Boolean,
    val dosage: String,
    val isDosagePredicted: Boolean,
    val frequencyStandardCode: String,
    val frequencyOriginalCode: String,
    val suggestedTriggerTimes: List<String>
)