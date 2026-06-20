package com.app.pharma_scan.scan.data.remote

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ScanRequest(
    @Json(name = "raw_extracted_text")
    val rawExtractedText: String
)

@JsonClass(generateAdapter = true)
data class ScanResponse(
    val status: String,
    val meta: MetaData,
    @Json(name = "prescribed_medicines")
    val prescribedMedicines: List<PrescribedMedicine>
)

@JsonClass(generateAdapter = true)
data class MetaData(
    @Json(name = "total_medicines_found")
    val totalMedicinesFound: Int,
    @Json(name = "processing_time_ms")
    val processingTimeMs: Double
)

@JsonClass(generateAdapter = true)
data class PrescribedMedicine(
    @Json(name = "medicine_name")
    val medicineName: String,
    @Json(name = "original_ocr_token")
    val originalOcrToken: String,
    @Json(name = "confidence_score")
    val confidenceScore: Double,
    @Json(name = "unverified_entity")
    val unverifiedEntity: Boolean,
    val dosage: Dosage,
    val frequency: Frequency
)

@JsonClass(generateAdapter = true)
data class Dosage(
    val value: String,
    @Json(name = "is_predicted")
    val isPredicted: Boolean
)

@JsonClass(generateAdapter = true)
data class Frequency(
    @Json(name = "standard_code")
    val standardCode: String,
    @Json(name = "original_code")
    val originalCode: String,
    @Json(name = "suggested_trigger_times")
    val suggestedTriggerTimes: List<String>
)