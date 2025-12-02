package com.example.gghhj

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.util.Log

class Flag18 : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val filter = IntentFilter("io.hextree.broadcast.FREE_FLAG").apply {
            priority = 999
        }

        val br = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                Log.e("TEST_RECEIVER", ">>>> broadcast caught <<<<")
                Log.e("TEST_RECEIVER", intent.extras.toString())
                setResultCode(1)
                setResultData("OK")
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            registerReceiver(br, filter, Context.RECEIVER_EXPORTED)
        }
    }
}