package com.example.callrecorder

import android.content.Context
import android.media.MediaPlayer
import android.widget.Toast


class AudioPlayer {
    private var mediaPlayer: MediaPlayer? = null

    fun play(filePath: String, context: Context) {
        try {
            mediaPlayer = MediaPlayer().apply {
                setDataSource(filePath)
                prepare()
                start()
            }
            Toast.makeText(context, "Playing audio", Toast.LENGTH_SHORT).show()
            mediaPlayer?.setOnCompletionListener {
                Toast.makeText(context, "Playback completed", Toast.LENGTH_SHORT).show()
                release()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    fun stop() {
        mediaPlayer?.stop()
        release()
    }

    private fun release() {
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
