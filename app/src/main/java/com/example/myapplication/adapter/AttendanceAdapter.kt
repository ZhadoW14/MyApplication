package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.Attendance
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AttendanceAdapter :
    ListAdapter<Attendance, AttendanceAdapter.AttendanceViewHolder>(AttendanceDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AttendanceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_attendance, parent, false)
        return AttendanceViewHolder(view)
    }

    override fun onBindViewHolder(holder: AttendanceViewHolder, position: Int) {
        val attendance = getItem(position)
        holder.bind(attendance)
    }

    class AttendanceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val textViewName: TextView = itemView.findViewById(R.id.textViewPersonName)
        private val textViewTime: TextView = itemView.findViewById(R.id.textViewTime)

        private val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())

        fun bind(attendance: Attendance) {
            textViewName.text = attendance.personName
            textViewTime.text = sdf.format(Date(attendance.timestamp))
        }
    }
}

class AttendanceDiffCallback : DiffUtil.ItemCallback<Attendance>() {

    override fun areItemsTheSame(oldItem: Attendance, newItem: Attendance): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Attendance, newItem: Attendance): Boolean {
        return oldItem == newItem
    }
}