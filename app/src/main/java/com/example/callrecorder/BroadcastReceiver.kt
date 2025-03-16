package com.example.callrecorder
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.telephony.TelephonyManager
import com.example.callrecorder.Utils.Companion.showNotification


class CallReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == TelephonyManager.ACTION_PHONE_STATE_CHANGED) {
            val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)

            when (state) {
                TelephonyManager.EXTRA_STATE_RINGING -> {
                    showNotification(context, "Incoming Call", "You have an incoming call")

                }
                TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                    showNotification(context, "Call Answered", "You are on a call")
                    val serviceIntent = Intent(context, CallRecordingService::class.java)
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        context.startForegroundService(serviceIntent)
                    }
                }
                TelephonyManager.EXTRA_STATE_IDLE -> {
                    showNotification(context, "Call Ended", "The call has ended")


                    val stopIntent = Intent(context, CallRecordingService::class.java)
                    context.stopService(stopIntent)
                }
            }
        }
    }
}