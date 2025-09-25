package com.example.shiftmanager.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.shiftmanager.R
import com.example.shiftmanager.notifications.NotificationHelper
import com.example.shiftmanager.notifications.NotificationUtils
import saman.zamani.persiandate.PersianDate
import saman.zamani.persiandate.PersianDateFormat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        NotificationUtils.createChannels(this)
        NotificationHelper.scheduleDailyShiftReminder(this, 8, 0)

        val dateTv: TextView = findViewById(R.id.dateText)
        val calBtn: Button = findViewById(R.id.openCalendarBtn)
        val listBtn: Button = findViewById(R.id.openListBtn)
        val settingsBtn: Button = findViewById(R.id.openSettingsBtn)
        val reportBtn: Button = findViewById(R.id.openReportBtn)

        val p = PersianDate()
        val f = PersianDateFormat("Y/m/d")
        dateTv.text = "امروز: ${f.format(p)}"

        calBtn.setOnClickListener { startActivity(Intent(this, CalendarActivity::class.java)) }
        listBtn.setOnClickListener { startActivity(Intent(this, ShiftListActivity::class.java)) }
        settingsBtn.setOnClickListener { startActivity(Intent(this, SettingsActivity::class.java)) }
        reportBtn.setOnClickListener { startActivity(Intent(this, ReportActivity::class.java)) }
    }
}
