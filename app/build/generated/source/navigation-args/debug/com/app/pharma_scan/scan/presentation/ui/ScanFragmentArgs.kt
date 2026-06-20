package com.app.pharma_scan.scan.presentation.ui

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class ScanFragmentArgs(
  public val prefillText: String = "",
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("prefillText", this.prefillText)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("prefillText", this.prefillText)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ScanFragmentArgs {
      bundle.setClassLoader(ScanFragmentArgs::class.java.classLoader)
      val __prefillText : String?
      if (bundle.containsKey("prefillText")) {
        __prefillText = bundle.getString("prefillText")
        if (__prefillText == null) {
          throw IllegalArgumentException("Argument \"prefillText\" is marked as non-null but was passed a null value.")
        }
      } else {
        __prefillText = ""
      }
      return ScanFragmentArgs(__prefillText)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ScanFragmentArgs {
      val __prefillText : String?
      if (savedStateHandle.contains("prefillText")) {
        __prefillText = savedStateHandle["prefillText"]
        if (__prefillText == null) {
          throw IllegalArgumentException("Argument \"prefillText\" is marked as non-null but was passed a null value")
        }
      } else {
        __prefillText = ""
      }
      return ScanFragmentArgs(__prefillText)
    }
  }
}
