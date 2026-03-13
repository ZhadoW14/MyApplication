package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.myapplication.database.AppDatabase
import com.example.myapplication.model.QRCodeEntry
import com.example.myapplication.repository.QRCodeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class QRCodeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: QRCodeRepository
    val allQRCodes: LiveData<List<QRCodeEntry>>

    init {
        val dao = AppDatabase.getDatabase(application).qrCodeDao()
        repository = QRCodeRepository(dao)
        allQRCodes = repository.allQRCodes
    }

    /**
     * Inserta un QR en la base de datos
     */
    fun insertQRCode(personName: String, qrContent: String) = viewModelScope.launch(Dispatchers.IO) {
        val qrEntry = QRCodeEntry(personName = personName, qrContent = qrContent)
        repository.insert(qrEntry)
    }

    /**
     * Elimina un QR de la base de datos
     */
    fun deleteQRCode(qr: QRCodeEntry) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(qr)
    }
}