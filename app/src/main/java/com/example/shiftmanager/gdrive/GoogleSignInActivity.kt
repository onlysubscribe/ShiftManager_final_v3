package com.example.shiftmanager.gdrive

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.shiftmanager.R
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential
import com.google.api.services.drive.DriveScopes
import java.util.*

class GoogleSignInActivity : AppCompatActivity() {
    private lateinit var signInClient: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gsignin)

        val btn: Button = findViewById(R.id.gs_sign_in_btn)

        // Configure sign-in to request the user's ID, email address, and basic profile.
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestScopes(com.google.android.gms.common.api.Scope(DriveScopes.DRIVE_FILE))
            .build()

        signInClient = GoogleSignIn.getClient(this, gso)

        val launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
                try {
                    val account = task.getResult(Exception::class.java)
                    onSignedIn(account)
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this, "ورود با خطا مواجه شد", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btn.setOnClickListener {
            val signInIntent = signInClient.signInIntent
            launcher.launch(signInIntent)
        }
    }

    private fun onSignedIn(account: GoogleSignInAccount?) {
        if (account == null) {
            Toast.makeText(this, "ورود انجام نشد", Toast.LENGTH_SHORT).show()
            return
        }
        // Create a GoogleAccountCredential that can be used by GoogleDriveManager
        val credential = GoogleAccountCredential.usingOAuth2(this, listOf(DriveScopes.DRIVE_FILE))
        credential.selectedAccount = account.account

        // Example: call upload
        // val mgr = GoogleDriveManager(this, credential)
        // val backup = com.example.shiftmanager.backup.BackupUtils.createBackupFile(this)
        // val id = mgr.uploadBackup(backup.absolutePath)
        Toast.makeText(this, "ورود انجام شد: " + (account.email ?: ""), Toast.LENGTH_LONG).show()
        // finish or navigate back
        finish()
    }
}
