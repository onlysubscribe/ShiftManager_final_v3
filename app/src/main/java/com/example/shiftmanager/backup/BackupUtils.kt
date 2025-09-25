package com.example.shiftmanager.backup

import android.content.Context
import com.example.shiftmanager.data.AppDatabase
import org.json.JSONObject
import java.io.File

object BackupUtils {
    fun createBackupFile(context: Context): File {
        val db = AppDatabase.getInstance(context)
        val root = JSONObject()
        root.put("shifts", db.dao().getAllShifts().map { it.toString() })
        root.put("overtime", db.dao().getAllOvertime().map { it.toString() })
        root.put("leaves", db.dao().getAllLeaves().map { it.toString() })

        val file = File(context.filesDir, "backup_" + System.currentTimeMillis() + ".json")
        file.writeText(root.toString())
        return file
    }
}
