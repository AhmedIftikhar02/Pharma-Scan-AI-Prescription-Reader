package com.app.pharma_scan.scan.presentation.viewmodels

import com.app.pharma_scan.base.BaseViewModel
import com.app.pharma_scan.core.result.Result
import com.app.pharma_scan.core.result.UiState
import com.app.pharma_scan.scan.domain.model.AnalysisResult
import com.app.pharma_scan.scan.domain.repository.ScanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ScanViewModel @Inject constructor(
    private val scanRepository: ScanRepository
) : BaseViewModel() {

    private val _uiState = MutableStateFlow<UiState<AnalysisResult>>(UiState.Idle)
    val uiState: StateFlow<UiState<AnalysisResult>> = _uiState.asStateFlow()

    fun analyzePrescription(rawText: String) {
        // Show validation error through the UI state
        if (rawText.isBlank()) {
            _uiState.value = UiState.Error(
                com.app.pharma_scan.core.result.AppException.ValidationError("Please enter some text to analyze")
            )
            return
        }

        launchSafe {
            _uiState.value = UiState.Loading
            when (val result = scanRepository.analyzePrescription(rawText)) {
                is Result.Success -> {
                    _uiState.value = UiState.Success(result.data)
                }
                is Result.Error -> {
                    _uiState.value = UiState.Error(result.exception)
                }
            }
        }
    }

    fun reset() {
        _uiState.value = UiState.Idle
    }
}