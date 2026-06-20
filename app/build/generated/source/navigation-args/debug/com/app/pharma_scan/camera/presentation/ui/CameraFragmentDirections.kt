package com.app.pharma_scan.camera.presentation.ui

import android.os.Bundle
import androidx.navigation.NavDirections
import com.app.pharma_scan.R
import kotlin.Int
import kotlin.String

public class CameraFragmentDirections private constructor() {
  private data class ActionCameraFragmentToScanFragment(
    public val prefillText: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_cameraFragment_to_scanFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("prefillText", this.prefillText)
        return result
      }
  }

  public companion object {
    public fun actionCameraFragmentToScanFragment(prefillText: String = ""): NavDirections =
        ActionCameraFragmentToScanFragment(prefillText)
  }
}
