package com.example.callrecorder

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE
import android.media.MediaRecorder
import android.os.Build
import android.os.Environment
import android.os.IBinder
import android.widget.Toast
import androidx.core.app.NotificationCompat
import com.example.callrecorder.Utils.Companion.showNotification
import java.io.File

class CallRecordingService : Service() {

    private var mediaRecorder: MediaRecorder? = null
    private var audioFile: File? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        //Creating a notification to start a foreground service
        val channelId = "recording_state_channel"
        val context = this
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
            .setContentTitle("Recording Service")
            .setContentText("message")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
//            startForeground(1, notification, FOREGROUND_SERVICE_TYPE_PHONE_CALL)
            startForeground(1, notification, FOREGROUND_SERVICE_TYPE_MICROPHONE)

        }

        startRecording()
        return START_STICKY
    }

//    private fun startRecording() {
//        val filePath = "${externalCacheDir?.absolutePath}/call_recording_${System.currentTimeMillis()}.mp3"
//
//        mediaRecorder = MediaRecorder().apply {
//            setAudioSource(MediaRecorder.AudioSource.VOICE_COMMUNICATION)
//            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
//            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
//            setOutputFile(filePath)
//            prepare()
//            start()
//        }
//
//        showNotification(this, "Call Recorder", "Recording started: $mediaRecorder")
//    }
//
//    private fun stopRecording() {
//        mediaRecorder?.apply {
//            stop()
//            reset()
//            release()
//        }
//
//        showNotification(this, "Call Recorder", "Recording stopped: $mediaRecorder")
//
//        mediaRecorder = null
//    }


    fun startRecording() {
        // Create an audio file in app-specific external storage
//        val fileName = "audio_recording_${System.currentTimeMillis()}.mp4" // Unique file name
        val fileName = "test.mp4" // Unique file name
        audioFile = File(getExternalFilesDir(Environment.DIRECTORY_MUSIC), fileName)

        try {
            mediaRecorder = MediaRecorder().apply {
                // Configure MediaRecorder
                setAudioSource(MediaRecorder.AudioSource.VOICE_COMMUNICATION) // Use VOICE_COMMUNICATION for call audio
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4) // Save in MP4 format
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC) // Use AAC encoder
                setAudioEncodingBitRate(128000) // Bitrate
                setAudioSamplingRate(44100) // Sampling rate

                // Set the output file path
                setOutputFile(audioFile?.absolutePath)

                // Prepare and start recording
                prepare()
                start()
                showNotification(this@CallRecordingService, "Call Recorder", "Recording started: $mediaRecorder")

            }
        } catch (e: Exception) {
//            Toast.makeText(this, "Error starting recording: ${e.message}", Toast.LENGTH_SHORT).show()
            showNotification(this@CallRecordingService, "Call Recorder", "Error starting recording: ${e.message}")
            e.printStackTrace()
        }
    }

    fun stopRecording() {
        try {
            mediaRecorder?.apply {
                stop()
                release()
                Toast.makeText(this@CallRecordingService, "Recording saved to: ${audioFile?.absolutePath}", Toast.LENGTH_LONG).show()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error stopping recording: ${e.message}", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        } finally {
            mediaRecorder = null
        }
    }

    override fun onDestroy() {
        stopRecording()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}