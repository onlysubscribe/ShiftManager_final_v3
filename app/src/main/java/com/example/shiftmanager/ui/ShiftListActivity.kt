package com.example.shiftmanager.ui

import android.app.AlertDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TimePicker
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.shiftmanager.R
import com.example.shiftmanager.data.Shift
import saman.zamani.persiandate.PersianDate
import saman.zamani.persiandate.PersianDateFormat

class ShiftListActivity : AppCompatActivity() {
    private val vm: ShiftViewModel by viewModels()
    private lateinit var adapter: ShiftAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shift_list)

        val recycler: RecyclerView = findViewById(R.id.shiftRecycler)
        recycler.layoutManager = LinearLayoutManager(this)
        adapter = ShiftAdapter(mutableListOf(), object : ShiftAdapter.Callback {
            override fun onEdit(shift: Shift) { showEditDialog(shift) }
            override fun onDelete(shift: Shift) { vm.deleteShift(shift) }
        })
        recycler.adapter = adapter

        val p = PersianDate()
        val f = PersianDateFormat("Y/m/d")
        val today = f.format(p)
        loadForDate(today)
    }

    private fun loadForDate(date: String) {
        val arr = com.example.shiftmanager.data.AppDatabase.getInstance(this).dao().shiftsForDate(date)
        adapter.update(arr.toMutableList())
    }

    private fun showEditDialog(shift: Shift) {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_add_shift, null)
        val spinner: Spinner = view.findViewById(R.id.shiftTypeSpinner)
        val startEt: EditText = view.findViewById(R.id.startTime)
        val endEt: EditText = view.findViewById(R.id.endTime)
        val wakeEt: EditText = view.findViewById(R.id.wakeTime)
        spinner.adapter = ArrayAdapter.createFromResource(this, R.array.shift_types, android.R.layout.simple_spinner_item)
        // set existing values
        startEt.setText(shift.startTime ?: "")
        endEt.setText(shift.endTime ?: "")
        wakeEt.setText(shift.wakeUpTime ?: "")
        AlertDialog.Builder(this)
            .setTitle("ویرایش شیفت")
            .setView(view)
            .setPositiveButton("ذخیره") { _, _ ->
                val updated = shift.copy(startTime = startEt.text.toString(), endTime = endEt.text.toString(), wakeUpTime = wakeEt.text.toString())
                vm.updateShift(updated)
                loadForDate(shift.dateJalali)
            }
            .setNegativeButton("لغو", null)
            .show()

        // time pickers when clicking edit fields (optional)
        startEt.setOnClickListener { pickTime(startEt) }
        endEt.setOnClickListener { pickTime(endEt) }
        wakeEt.setOnClickListener { pickTime(wakeEt) }
    }

    private fun pickTime(target: EditText) {
        val t = java.util.Calendar.getInstance()
        val dialog = TimePickerDialog(this, { _: TimePicker, hour: Int, minute: Int ->
            target.setText(String.format("%02d:%02d", hour, minute))
        }, t.get(java.util.Calendar.HOUR_OF_DAY), t.get(java.util.Calendar.MINUTE), true)
        dialog.show()
    }
}
