package com.example.myapplication.repository

import androidx.lifecycle.LiveData
import com.example.myapplication.database.QRCodeDao
import com.example.myapplication.model.QRCodeEntry

class QRCodeRepository(private val dao: QRCodeDao) {

    val allQRCodes: LiveData<List<QRCodeEntry>> = dao.getAllQRCodes()

    suspend fun insert(qr: QRCodeEntry) {
        dao.insert(qr)
    }

    suspend fun delete(qr: QRCodeEntry) {
        dao.delete(qr)
    }
}