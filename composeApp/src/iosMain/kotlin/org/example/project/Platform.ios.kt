package org.example.project

class IOSPlatform: Platform {
    override val name: String = rustCallBack?.getRustString() ?: "BROKEN"
}

actual fun getPlatform(): Platform = IOSPlatform()

interface RustCallback {
    fun getRustString() : String
}

private var rustCallBack: RustCallback? = null

// Callback from swift that allows settings of firebase callback
@Suppress("unused")
fun rustCallback(callback: RustCallback) {
    rustCallBack = callback
}
