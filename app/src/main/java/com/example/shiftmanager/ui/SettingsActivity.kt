package com.example.shiftmanager.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.shiftmanager.R
import com.example.shiftmanager.gdrive.GoogleDriveHelper

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val gdriveBtn: Button = findViewById(R.id.gdriveBtn)
        gdriveBtn.setOnClickListener {
            // Start OAuth flow (sample)
            startActivity(Intent(this, GoogleDriveHelper::class.java))
        }
    }
}
