package com.example.myapplication.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.model.QRCodeEntry

@Dao
interface QRCodeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(qr: QRCodeEntry)

    @Query("SELECT * FROM qrcodes ORDER BY personName ASC")
    fun getAllQRCodes(): LiveData<List<QRCodeEntry>>

    @Delete
    suspend fun delete(qr: QRCodeEntry)
}