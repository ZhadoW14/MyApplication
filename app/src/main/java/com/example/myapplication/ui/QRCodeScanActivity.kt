package com.example.myapplication.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.model.Attendance
import com.example.myapplication.viewmodel.AttendanceViewModel
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

class QRCodeScanActivity : AppCompatActivity() {

    private val attendanceViewModel: AttendanceViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        scanQRCode()
    }

    private fun scanQRCode() {
        val options = ScanOptions().apply {
            setPrompt("Escanea el QR")
            setBeepEnabled(true)
        }
        barcodeLauncher.launch(options)
    }

    private val barcodeLauncher = registerForActivityResult(ScanContract()) { result ->
        if (!result.contents.isNullOrEmpty()) {
            val name = result.contents.removePrefix("QR:").trim()

            if (name.isNotEmpty()) {
                val attendance = Attendance(
                    personName = name,
                    timestamp = System.currentTimeMillis()
                )

                attendanceViewModel.insertAttendance(attendance)

                Toast.makeText(this, "Asistencia registrada para $name", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "QR inválido", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Escaneo cancelado", Toast.LENGTH_SHORT).show()
        }

        finish()
    }
}