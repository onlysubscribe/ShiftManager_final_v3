package com.example.shiftmanager.gdrive

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.AsyncTask
import android.widget.Toast
import com.google.api.client.extensions.android.http.AndroidHttp
import com.google.api.client.googleapis.auth.oauth2.GoogleCredential
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential
import com.google.api.client.googleapis.json.GoogleJsonResponseException
import com.google.api.client.json.gson.GsonFactory
import com.google.api.services.drive.Drive
import com.google.api.services.drive.model.File
import java.io.FileInputStream
import java.io.InputStreamReader
import java.util.Collections

/**
 * GoogleDriveManager (sample)
 *
 * IMPORTANT:
 * - This is a sample helper that uses Google Drive REST client libraries.
 * - You MUST configure OAuth 2.0 credentials in Google Cloud Console and obtain an OAuth token.
 * - For production use, prefer using Google Sign-In for Android and then a Drive REST client with the obtained token.
 *
 * Steps to use:
 * 1. Create OAuth Client ID in Google Cloud Console (type: Android or Other).
 * 2. Add appropriate scopes (https://www.googleapis.com/auth/drive.file) to request upload access.
 * 3. Use Google Sign-In to obtain an authenticated account and token, then create Drive service and call uploadFile/downloadFile.
 *
 * Below methods are synchronous and should be called from background threads (or convert to coroutines).
 */

class GoogleDriveManager(private val context: Context, private val credential: GoogleAccountCredential) {

    private fun buildService(): Drive {
        val httpTransport = AndroidHttp.newCompatibleTransport()
        val jsonFactory = GsonFactory.getDefaultInstance()
        return Drive.Builder(httpTransport, jsonFactory, credential)
            .setApplicationName("ShiftManager")
            .build()
    }

    fun uploadBackup(localFilePath: String, remoteFolderId: String? = null): String? {
        try {
            val service = buildService()
            val metadata = File()
            val javaFile = java.io.File(localFilePath)
            metadata.name = javaFile.name
            if (remoteFolderId != null) {
                metadata.parents = listOf(remoteFolderId)
            }
            val content = com.google.api.client.http.FileContent("application/json", javaFile)
            val created = service.files().create(metadata, content).setFields("id,name").execute()
            return created.id
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    fun downloadFile(fileId: String, destPath: String): Boolean {
        try {
            val service = buildService()
            val output = java.io.FileOutputStream(destPath)
            service.files().get(fileId).executeMediaAndDownloadTo(output)
            output.close()
            return true
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
    }
}
