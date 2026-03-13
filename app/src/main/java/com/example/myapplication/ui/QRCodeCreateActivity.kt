package com.example.myapplication.ui

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import com.example.myapplication.viewmodel.QRCodeViewModel
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder

class QRCodeCreateActivity : AppCompatActivity() {

    private val qrViewModel: QRCodeViewModel by viewModels()

    private lateinit var editTextName: EditText
    private lateinit var buttonGenerate: Button
    private lateinit var imageViewQR: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qrcode_create)

        // Inicializar views
        editTextName = findViewById(R.id.editTextPersonName)
        buttonGenerate = findViewById(R.id.buttonGenerateQR)
        imageViewQR = findViewById(R.id.imageViewQR)

        buttonGenerate.setOnClickListener {
            val name = editTextName.text.toString().trim()

            if (name.isEmpty()) {
                Toast.makeText(this, "Ingresa un nombre", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                // Generar contenido y bitmap del QR
                val content = "QR:$name"
                val encoder = BarcodeEncoder()
                val bitmap: Bitmap = encoder.encodeBitmap(content, BarcodeFormat.QR_CODE, 400, 400)

                // Mostrar QR en ImageView
                imageViewQR.setImageBitmap(bitmap)

                // Guardar en la base de datos a través del ViewModel
                qrViewModel.insertQRCode(name, content)

                Toast.makeText(this, "QR creado y guardado", Toast.LENGTH_SHORT).show()

            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this, "Error al generar el QR", Toast.LENGTH_SHORT).show()
            }
        }
    }
}