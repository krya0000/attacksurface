package com.example.gghhj

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle

class Flag25 : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val intent = Intent()
        intent.setClassName("io.hextree.attacksurface",
            "io.hextree.attacksurface.services.Flag25Service")
        val lockCount = 4
        for (i in 0 until lockCount) {
            intent.action = "io.hextree.services.UNLOCK$i"
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(intent)
            }
        }
    }}