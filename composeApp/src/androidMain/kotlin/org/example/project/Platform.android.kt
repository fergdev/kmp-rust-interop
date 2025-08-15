package org.example.project

import android.os.Build

object RustLib {
    init {
        System.loadLibrary("r_print") // Name of your .so/.dylib/.dll
    }

    external fun printFromRust(): String
}

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT} " + RustLib.printFromRust()
}

actual fun getPlatform(): Platform = AndroidPlatform()