package com.example.shiftmanager.gdrive

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// IMPORTANT: This is a *sample* OAuth flow launcher. In a production app you should use
// Google Sign-In or the Google Drive REST API client with proper OAuth credentials and token storage.
// You must create OAuth credentials at Google Cloud Console and add them to the app.
class GoogleDriveHelper : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // For demo we open Google Drive web UI; for real upload use Drive REST API with OAuth 2.0
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://drive.google.com/drive/my-drive"))
        if (intent.resolveActivity(packageManager) != null) startActivity(intent) else Toast.makeText(this, "برنامه‌ای برای باز کردن Google Drive پیدا نشد", Toast.LENGTH_SHORT).show()
        finish()
    }
}
