package com.example.gghhj

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log


class Broadcast  : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent) {
            Log.i("Flag18Receiver", "Broadcast intercepted!")
            val flag = intent.getStringExtra("flag")
            Log.i("Flag18Receiver", "flag = " + flag)
            setResultCode(1)
            setResultData("OK")
        }
    }
