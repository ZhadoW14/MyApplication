package com.example.myapplication.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class MenuActivity : AppCompatActivity() {

    private lateinit var buttonScanQR: Button
    private lateinit var buttonCreateQR: Button
    private lateinit var buttonListQR: Button
    private lateinit var buttonAttendance: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        // Inicializar botones con los IDs del layout
        buttonScanQR = findViewById(R.id.buttonScanQR)
        buttonCreateQR = findViewById(R.id.buttonCreateQR)
        buttonListQR = findViewById(R.id.buttonListQR)
        buttonAttendance = findViewById(R.id.buttonAttendance)

        // Configurar navegación a cada pantalla
        buttonScanQR.setOnClickListener {
            startActivity(Intent(this, QRCodeScanActivity::class.java))
        }

        buttonCreateQR.setOnClickListener {
            startActivity(Intent(this, QRCodeCreateActivity::class.java))
        }

        buttonListQR.setOnClickListener {
            startActivity(Intent(this, QRCodeListActivity::class.java))
        }

        buttonAttendance.setOnClickListener {
            startActivity(Intent(this, AttendanceListActivity::class.java))
        }
    }
}