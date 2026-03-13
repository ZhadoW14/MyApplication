package com.example.myapplication.repository

import androidx.lifecycle.LiveData
import com.example.myapplication.database.AttendanceDao
import com.example.myapplication.model.Attendance

class AttendanceRepository(private val dao: AttendanceDao) {

    // Corregido: coincide con el DAO
    val allAttendance: LiveData<List<Attendance>> = dao.getAllAttendances()

    suspend fun insert(attendance: Attendance) {
        dao.insert(attendance)
    }
}