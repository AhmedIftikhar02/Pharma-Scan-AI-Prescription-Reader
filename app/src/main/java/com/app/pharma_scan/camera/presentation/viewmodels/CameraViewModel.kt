package com.app.pharma_scan.camera.presentation.viewmodels

import com.app.pharma_scan.base.BaseViewModel
import com.app.pharma_scan.camera.presentation.ui.CameraFragmentDirections
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject

@HiltViewModel
class CameraViewModel @Inject constructor() : BaseViewModel() {

    private val _navigateToReview = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val navigateToReview = _navigateToReview.asSharedFlow()

    fun onTextCaptured(rawText: String) {
        _navigateToReview.tryEmit(rawText)
    }
}