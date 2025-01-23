package com.example.callrecorder
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import androidx.core.app.NotificationCompat

private fun showNotification(context: Context, title: String, message: String) {
    val channelId = "call_state_channel"
    val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    // Create a notification channel for Android 8.0+
    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            channelId,
            "Call State Notifications",
            NotificationManager.IMPORTANCE_HIGH
        )
        notificationManager.createNotificationChannel(channel)
    }

    // Build the notification
    val notification = NotificationCompat.Builder(context, channelId)
        .setSmallIcon(android.R.drawable.ic_notification_overlay)
        .setContentTitle(title)
        .setContentText(message)
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .build()

    // Show the notification
    notificationManager.notify(1, notification)
}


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
                }
                TelephonyManager.EXTRA_STATE_IDLE -> {
                    showNotification(context, "Call Ended", "The call has ended")
                }
            }
        }
    }
}