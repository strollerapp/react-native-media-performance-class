package com.strollerapp.mediaperformanceclass

import android.content.pm.PackageManager
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import java.util.concurrent.Executors

class MediaPerformanceClassModule(reactContext: ReactApplicationContext) :
  NativeMediaPerformanceClassSpec(reactContext) {

  init {
    MediaPerformanceClassStore.prefetch(reactContext.applicationContext)
  }

  override fun getMediaPerformanceClass(promise: Promise) {
    val context = reactApplicationContext.applicationContext

    executor.execute {
      promise.resolve(MediaPerformanceClassStore.get(context).toDouble())
    }
  }

  override fun checkIsVulkan11Supported(): Boolean =
    reactApplicationContext.packageManager.hasSystemFeature(
      PackageManager.FEATURE_VULKAN_HARDWARE_VERSION,
      VULKAN_1_1
    )

  companion object {
    const val NAME = NativeMediaPerformanceClassSpec.NAME

    //? Vulkan version encoding: major << 22 | minor << 12
    private const val VULKAN_1_1 = 0x401000

    private val executor = Executors.newSingleThreadExecutor()
  }
}
