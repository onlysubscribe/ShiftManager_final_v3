package com.example.shiftmanager.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.shiftmanager.R
import com.example.shiftmanager.data.Shift

class ShiftAdapter(private var items: MutableList<Shift>, private val cb: Callback) : RecyclerView.Adapter<ShiftAdapter.VH>() {
    interface Callback { fun onEdit(shift: Shift); fun onDelete(shift: Shift) }
    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val title: TextView = v.findViewById(R.id.shiftTitle)
        val times: TextView = v.findViewById(R.id.shiftTimes)
        val editBtn: ImageButton = v.findViewById(R.id.editBtn)
        val delBtn: ImageButton = v.findViewById(R.id.delBtn)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_shift, parent, false)
        return VH(v)
    }
    override fun onBindViewHolder(holder: VH, position: Int) {
        val s = items[position]
        holder.title.text = "${'$'}{s.dateJalali} — ${'$'}{s.shiftType}"
        holder.times.text = "شروع: ${'$'}{s.startTime ?: "—"}  پایان: ${'$'}{s.endTime ?: "—"}  بیدار: ${'$'}{s.wakeUpTime ?: "—"}"
        holder.editBtn.setOnClickListener { cb.onEdit(s) }
        holder.delBtn.setOnClickListener { cb.onDelete(s) }
    }
    override fun getItemCount() = items.size
    fun update(new: MutableList<Shift>) { items = new; notifyDataSetChanged() }
}
