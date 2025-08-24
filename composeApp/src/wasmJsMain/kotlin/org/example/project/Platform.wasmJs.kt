package org.example.project

@JsFun("() => window.getFromRustSync()")
external fun printFromRust(): String

class WasmPlatform: Platform {
    override val name: String = printFromRust()
}

actual fun getPlatform(): Platform = WasmPlatform()
