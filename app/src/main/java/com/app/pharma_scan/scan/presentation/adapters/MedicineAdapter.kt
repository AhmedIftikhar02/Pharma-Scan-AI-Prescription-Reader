package com.app.pharma_scan.scan.presentation.adapters

import android.view.View
import android.widget.TextView
import androidx.core.view.isVisible
import com.app.pharma_scan.base.BaseAdapter
import com.app.pharma_scan.databinding.ItemMedicineBinding
import com.app.pharma_scan.scan.domain.model.Medicine
import java.text.DecimalFormat

class MedicineAdapter : BaseAdapter<Medicine, ItemMedicineBinding>(
    bindingInflater = ItemMedicineBinding::inflate,
    areItemsTheSame = { old, new -> old.medicineName == new.medicineName },
    areContentsTheSame = { old, new -> old == new }
) {

    private val decimalFormat = DecimalFormat("#.##")

    override fun bind(binding: ItemMedicineBinding, item: Medicine, position: Int) {
        binding.apply {
            tvMedicineName.text = item.medicineName
            tvConfidence.text = "${decimalFormat.format(item.confidenceScore)}%"

            // Use AndroidX's built-in isVisible extension
            tvOriginalToken.text = "OCR: ${item.originalOcrToken}"
            tvOriginalToken.isVisible = item.originalOcrToken != item.medicineName

            tvDosage.text = "Dosage: ${item.dosage}${if (item.isDosagePredicted) " (predicted)" else ""}"

            tvFrequency.text = "Frequency: ${item.frequencyOriginalCode}"

            tvTriggerTimes.text = if (item.suggestedTriggerTimes.isNotEmpty()) {
                "Take at: ${item.suggestedTriggerTimes.joinToString(", ")}"
            } else {
                "No suggested times"
            }

            tvUnverified.isVisible = item.unverifiedEntity
        }
    }
}