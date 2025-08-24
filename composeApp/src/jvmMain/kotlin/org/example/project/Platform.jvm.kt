package org.example.project

object RustLib {
    init {
        val libName = "libr_print.dylib"
        val resPath = "/$libName"               // e.g. put it at src/jvmMain/resources/libr_print.dylib
        val url = RustLib::class.java.getResource(resPath)
            ?: error("Native lib not found on classpath: $resPath")

        val tmp = kotlin.io.path.createTempFile(prefix = "r_print_", suffix = ".dylib")
        url.openStream().use { input ->
            java.nio.file.Files.newOutputStream(tmp).use { output -> input.copyTo(output) }
        }
        System.load(tmp.toAbsolutePath().toString())
    }

    external fun printFromRust(): String
}

class JVMPlatform: Platform {
    override val name: String = RustLib.printFromRust()
}

actual fun getPlatform(): Platform = JVMPlatform()