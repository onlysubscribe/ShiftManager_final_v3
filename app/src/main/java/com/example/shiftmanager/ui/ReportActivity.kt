package com.example.shiftmanager.ui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.shiftmanager.R
import com.opencsv.CSVWriter
import java.io.File
import java.io.FileWriter
import saman.zamani.persiandate.PersianDate
import saman.zamani.persiandate.PersianDateFormat

class ReportActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)
        val tv: TextView = findViewById(R.id.monthSummary)
        val exportBtn: Button = findViewById(R.id.exportCsvBtn)
        val p = PersianDate()
        val f = PersianDateFormat("Y/m")
        val prefix = f.format(p) // e.g., 1404/06
        val db = com.example.shiftmanager.data.AppDatabase.getInstance(this)
        val sum = db.dao().monthlyOvertimeSum(prefix) ?: 0
        tv.text = "جمع اضافه‌کاری ماه ($prefix): $sum دقیقه"

        exportBtn.setOnClickListener {
            try {
                val file = File(filesDir, "report_${prefix}.csv")
                val writer = CSVWriter(FileWriter(file))
                writer.writeNext(arrayOf("تاریخ", "نوع", "دقیقه"))
                // Write overtime rows
                db.dao().getAllOvertime().forEach {
                    writer.writeNext(arrayOf(it.dateJalali, "اضافه‌کاری", it.minutes.toString()))
                }
                writer.close()
                Toast.makeText(this, "CSV ذخیره شد: ${file.absolutePath}", Toast.LENGTH_LONG).show()
            } catch (e: Exception) { e.printStackTrace(); Toast.makeText(this, "خطا در خروجی CSV", Toast.LENGTH_SHORT).show() }
        }
    }
}
