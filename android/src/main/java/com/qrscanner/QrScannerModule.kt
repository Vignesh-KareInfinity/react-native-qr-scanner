package com.qrscanner

import android.app.Activity
import android.content.Intent
import com.facebook.react.bridge.ActivityEventListener
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.module.annotations.ReactModule
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning

@ReactModule(name = QrScannerModule.NAME)
class QrScannerModule(reactContext: ReactApplicationContext) :
  NativeQrScannerSpec(reactContext) {

  override fun getName(): String {
    return NAME
  }

  // Example method
  // See https://reactnative.dev/docs/native-modules-android
  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  override fun scan(promise: Promise) {
    val activity = currentActivity;
    if (activity == null) {
      promise.reject("NO_ACTIVITY", "Activity doesn't exist")
      return
    }

    val options = GmsBarcodeScannerOptions.Builder()
      .setBarcodeFormats(Barcode.FORMAT_ALL_FORMATS, Barcode.FORMAT_QR_CODE)
      .build()
    val scanner = GmsBarcodeScanning.getClient(activity, options)
    scanner.startScan()
      .addOnSuccessListener { barcode ->
        promise.resolve(barcode.rawValue ?: "")
      }
      .addOnCanceledListener {
        promise.reject("SCAN_CANCELED", "User canceled the scan")
      }
      .addOnFailureListener { e ->
        promise.reject("SCAN_FAILED", e.message, e)
      }
  }


  companion object {
    const val NAME = "QrScanner"
  }
}
