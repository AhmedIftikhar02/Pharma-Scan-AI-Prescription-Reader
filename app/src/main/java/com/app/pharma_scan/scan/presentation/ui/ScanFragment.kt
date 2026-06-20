package com.app.pharma_scan.scan.presentation.ui

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.pharma_scan.base.BaseFragment
import com.app.pharma_scan.common.extensions.collectLifecycleFlow
import com.app.pharma_scan.core.result.UiState
import com.app.pharma_scan.databinding.FragmentScanBinding
import com.app.pharma_scan.scan.presentation.adapters.MedicineAdapter
import com.app.pharma_scan.scan.presentation.viewmodels.ScanViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ScanFragment : BaseFragment<FragmentScanBinding>(FragmentScanBinding::inflate) {

    private val viewModel: ScanViewModel by viewModels()
    private val args: ScanFragmentArgs by navArgs()
    private val adapter = MedicineAdapter()

    override fun setupViews() {
        binding.rvResults.layoutManager = LinearLayoutManager(requireContext())
        binding.rvResults.adapter = adapter

        binding.btnRescan.setOnClickListener {
            findNavController().navigateUp()
        }

        if (args.prefillText.isNotBlank()) {
            viewModel.analyzePrescription(args.prefillText)
        } else {
            binding.stateLayout.showError("No prescription text captured") {
                findNavController().navigateUp()
            }
        }
    }

    override fun observeData() {
        viewModel.uiState.collectLifecycleFlow(this) { state ->
            when (state) {
                is UiState.Idle -> Unit
                is UiState.Loading -> binding.stateLayout.showLoading()
                is UiState.Success -> {
                    binding.stateLayout.showContent()
                    adapter.submitList(state.data.prescribedMedicines)
                }
                is UiState.Empty -> binding.stateLayout.showEmpty("No medicines found")
                is UiState.Error -> binding.stateLayout.showError(state.exception.message) {
                    viewModel.analyzePrescription(args.prefillText)
                }
            }
        }
    }
}