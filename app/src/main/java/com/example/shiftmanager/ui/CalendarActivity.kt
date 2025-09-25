package com.example.shiftmanager.ui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.shiftmanager.R
import saman.zamani.persiandate.PersianDate
import saman.zamani.persiandate.PersianDateFormat
import java.io.InputStreamReader
import org.json.JSONObject

class CalendarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendar)
        val info: TextView = findViewById(R.id.calendarInfo)
        val openPicker: Button = findViewById(R.id.openPickerBtn)

        // count holidays
        try {
            val isr = InputStreamReader(assets.open("holidays.json"), "UTF-8")
            val json = isr.readText()
            val obj = JSONObject(json)
            val p = PersianDate()
            val f = PersianDateFormat("Y")
            val year = f.format(p)
            val yearObj = obj.optJSONObject(year)
            val count = yearObj?.length() ?: 0
            info.text = "تعداد تعطیلات ثبت‌شده در $year: $count"
        } catch (e: Exception) { e.printStackTrace() }

        openPicker.setOnClickListener {
            // Integration point: open PersianDatePicker or custom calendar view
            Toast.makeText(this, "در این ساختار می‌توانید PersianDatePicker را نمایش دهید.", Toast.LENGTH_LONG).show()
        }
    }
}
