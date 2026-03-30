package com.example.dailypulse

import android.content.res.Resources
import android.os.Build
import android.util.Log
import kotlin.math.round



actual fun getPlatformInfo(): Platform {
    return Platform(
        osName = "Android",
        osVersion = "${Build.VERSION.SDK_INT}",
        deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}",
        density = round(Resources.getSystem().displayMetrics.density).toInt()
    )
}