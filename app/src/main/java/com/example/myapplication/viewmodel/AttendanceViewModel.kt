package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.myapplication.database.AppDatabase
import com.example.myapplication.model.Attendance
import com.example.myapplication.repository.AttendanceRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AttendanceViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AttendanceRepository
    val allAttendance: LiveData<List<Attendance>>

    init {
        val dao = AppDatabase.getDatabase(application).attendanceDao()
        repository = AttendanceRepository(dao)
        allAttendance = repository.allAttendance
    }

    /**
     * Inserta una asistencia solo si no existe para la persona en la fecha actual
     */
    fun insertAttendance(attendance: Attendance) = viewModelScope.launch(Dispatchers.IO) {
        val startOfDay = getStartOfDay(attendance.timestamp)
        val endOfDay = getEndOfDay(attendance.timestamp)

        val alreadyExists = allAttendance.value?.any {
            it.personName == attendance.personName &&
                    it.timestamp in startOfDay..endOfDay
        } ?: false

        if (!alreadyExists) {
            repository.insert(attendance)
        }
    }

    private fun getStartOfDay(timestamp: Long): Long {
        val cal = java.util.Calendar.getInstance().apply { timeInMillis = timestamp }
        cal.set(java.util.Calendar.HOUR_OF_DAY, 0)
        cal.set(java.util.Calendar.MINUTE, 0)
        cal.set(java.util.Calendar.SECOND, 0)
        cal.set(java.util.Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    private fun getEndOfDay(timestamp: Long): Long {
        val cal = java.util.Calendar.getInstance().apply { timeInMillis = timestamp }
        cal.set(java.util.Calendar.HOUR_OF_DAY, 23)
        cal.set(java.util.Calendar.MINUTE, 59)
        cal.set(java.util.Calendar.SECOND, 59)
        cal.set(java.util.Calendar.MILLISECOND, 999)
        return cal.timeInMillis
    }
}