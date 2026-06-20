package com.app.pharma_scan.camera.presentation.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import android.view.View
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import com.app.pharma_scan.base.BaseFragment
import com.app.pharma_scan.camera.analyzer.TextAnalyzer
import com.app.pharma_scan.camera.presentation.viewmodels.CameraViewModel
import com.app.pharma_scan.common.extensions.collectLifecycleFlow
import com.app.pharma_scan.databinding.FragmentCameraBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

@AndroidEntryPoint
class CameraFragment : BaseFragment<FragmentCameraBinding>(FragmentCameraBinding::inflate) {

    private val viewModel: CameraViewModel by viewModels()

    private lateinit var cameraExecutor: ExecutorService
    private var imageAnalysis: ImageAnalysis? = null
    private var isCaptureTriggered = false

    private val permissionLauncher: ActivityResultLauncher<String> = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted: Boolean ->
        when {
            granted -> startCamera()
            shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) -> {
                binding.stateLayout.showError("Camera access is needed to scan prescriptions") {
                    requestCameraPermission() // ← was permissionLauncher.launch(...) directly — that's the bug
                }
            }
            else -> {
                binding.stateLayout.showError("Camera permission permanently denied. Enable it in Settings.") {
                    openAppSettings()
                }
            }
        }
    }

    private fun requestCameraPermission() {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    private fun openAppSettings() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", requireContext().packageName, null)
        }
        startActivity(intent)
    }

    private fun checkCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED -> startCamera()
            else -> requestCameraPermission()
        }
    }

    override fun setupViews() {
        cameraExecutor = Executors.newSingleThreadExecutor()
        binding.scanFrameGuide.setLayerType(View.LAYER_TYPE_SOFTWARE, null)
        binding.btnShutter.setOnClickListener {
            isCaptureTriggered = true
            binding.stateLayout.showLoading()
        }
        checkCameraPermission()
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(requireContext())
        cameraProviderFuture.addListener({
            val cameraProvider: ProcessCameraProvider = cameraProviderFuture.get()

            val preview: Preview = Preview.Builder().build().also { p ->
                p.surfaceProvider = binding.previewView.surfaceProvider
            }

            val analysis: ImageAnalysis = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build()

            val analyzer: TextAnalyzer = TextAnalyzer(
                onTextExtracted = { rawText: String -> handleOcrResult(rawText) },
                onError = { e: Exception -> handleOcrError(e) }
            )
            analysis.setAnalyzer(cameraExecutor, analyzer)
            imageAnalysis = analysis

            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(
                    viewLifecycleOwner,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    analysis
                )
            } catch (e: Exception) {
                binding.stateLayout.showError("Camera init failed: ${e.message}") { startCamera() }
            }
        }, ContextCompat.getMainExecutor(requireContext()))
    }

    override fun observeData() {
        viewModel.navigateToReview.collectLifecycleFlow(this) { rawText ->
            navigate(CameraFragmentDirections.actionCameraFragmentToScanFragment(prefillText = rawText))
        }
    }

    private fun handleOcrResult(rawText: String) {
        if (!isCaptureTriggered) return
        isCaptureTriggered = false

        requireActivity().runOnUiThread {
            binding.stateLayout.showContent()
            viewModel.onTextCaptured(rawText)
        }
    }

    private fun handleOcrError(e: Exception) {
        if (!isCaptureTriggered) return
        isCaptureTriggered = false
        requireActivity().runOnUiThread {
            binding.stateLayout.showError("Couldn't read text: ${e.message}") { isCaptureTriggered = true }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        cameraExecutor.shutdown()
    }
}