package com.example.dailypulse

import platform.Foundation.NSLog
import platform.UIKit.UIDevice
import platform.UIKit.UIScreen

actual fun getPlatformInfo(): Platform {
    return Platform(
        osName = UIDevice.currentDevice.systemName,
        osVersion = UIDevice.currentDevice.systemVersion,
        deviceModel = UIDevice.currentDevice.model,
        density = UIScreen.mainScreen.scale.toInt()
    )

}
