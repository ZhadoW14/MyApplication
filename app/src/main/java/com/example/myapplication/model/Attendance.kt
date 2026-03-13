package com.example.myapplication.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "attendance")
data class Attendance(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val personName: String,

    val timestamp: Long
)