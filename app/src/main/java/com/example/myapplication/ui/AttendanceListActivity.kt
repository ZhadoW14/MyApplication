package com.example.myapplication.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.adapter.AttendanceAdapter
import com.example.myapplication.viewmodel.AttendanceViewModel

class AttendanceListActivity : AppCompatActivity() {

    private val attendanceViewModel: AttendanceViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AttendanceAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_attendance_list)

        // Inicializar RecyclerView y Adapter
        recyclerView = findViewById(R.id.recyclerViewAttendance)
        adapter = AttendanceAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Observar cambios en la lista de asistencias
        attendanceViewModel.allAttendance.observe(this) { list ->
            adapter.submitList(list)
        }
    }
}