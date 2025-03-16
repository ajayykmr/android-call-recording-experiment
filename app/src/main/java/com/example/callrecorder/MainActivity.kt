package com.example.callrecorder

import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Environment
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.File

class MainActivity : AppCompatActivity() {

    private val PERMISSION_REQUEST_CODE = 101
    //access button using button id

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        requestPermissionsIfNeeded()

        writeToAppSpecificExternalStorage("test.txt", "Hello, external storage!")
        readFromAppSpecificExternalStorage("test.txt")

        val audioPlayer = AudioPlayer()

        val playButton = findViewById<Button>(R.id.btn_play)
        playButton.setOnClickListener {
            val fileName = "test.mp4"
            val file = File(getExternalFilesDir(Environment.DIRECTORY_MUSIC), fileName)

            try {
                if (file.exists()) {
                    val content = file.readText() // Read the content from the file
                    audioPlayer.play(file.absolutePath, this)
                } else {
                    Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this, "Error reading file: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        val stopButton = findViewById<Button>(R.id.btn_stop)

        stopButton.setOnClickListener {
            audioPlayer.stop()
        }
    }

    private fun hasPermissions(permissions: Array<String>): Boolean {
        return permissions.all { checkSelfPermission(it) == PackageManager.PERMISSION_GRANTED }
    }

    private fun requestPermissionsIfNeeded() {
        val permissions = arrayOf(
            android.Manifest.permission.RECORD_AUDIO,
            android.Manifest.permission.READ_PHONE_STATE,
//            android.Manifest.permission.WRITE_EXTERNAL_STORAGE
        )

        if (!hasPermissions(permissions)) {
//            requestPermissions(permissions, PERMISSION_REQUEST_CODE)
        } else
        {
            Toast.makeText(this, "All Permissions granted", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                Toast.makeText(this, "Permissions granted", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Permissions denied", Toast.LENGTH_SHORT).show()
            }
        }
    }




    private fun writeCheck(){
        val fileName = "example.txt"
        val fileContent = "Hello, external storage!"
        val file = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), fileName)

        try {
            file.writeText(fileContent)

            Toast.makeText(this, "File written: ${file.absolutePath}", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }

    }

    fun writeToAppSpecificExternalStorage(fileName: String, fileContent: String) {

        val file = File(getExternalFilesDir(null), fileName)

        try {
            file.writeText(fileContent) // Write the content to the file
//            showNotification(this, "File written", "${file.absolutePath}")
        } catch (e: Exception) {
            Toast.makeText(this, "Error writing file: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    fun readFromAppSpecificExternalStorage(fileName: String) {
        // Get the file location
        val file = File(getExternalFilesDir(Environment.DIRECTORY_MUSIC), fileName)

        try {
            if (file.exists()) {
                val content = file.readText() // Read the content from the file
                Toast.makeText(this, "Read Pass: $content", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error reading file: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }


//    override fun onRequestPermissionsResult(
//        requestCode: Int,
//        permissions: Array<out String>,
//        grantResults: IntArray
//    ) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
//
//        if (requestCode == PERMISSION_REQUEST_CODE) {
//            val deniedPermissions = mutableListOf<String>()
//
//            // Check each permission and its corresponding grant result
//            for (i in permissions.indices) {
//                if (grantResults[i] != PackageManager.PERMISSION_GRANTED) {
//                    deniedPermissions.add(permissions[i])
//                }
//            }
//
//            if (deniedPermissions.isEmpty()) {
//                Toast.makeText(this, "All permissions granted", Toast.LENGTH_SHORT).show()
//            } else {
//                Toast.makeText(this, "Permissions denied: ${deniedPermissions.joinToString()}", Toast.LENGTH_LONG).show()
//            }
//        }
//    }

}