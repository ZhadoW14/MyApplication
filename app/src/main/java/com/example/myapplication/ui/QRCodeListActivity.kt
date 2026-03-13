package com.example.myapplication.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.viewmodel.QRCodeViewModel

class QRCodeListActivity : AppCompatActivity() {

    private val qrViewModel: QRCodeViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: QRCodeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qrcode_list)

        recyclerView = findViewById(R.id.recyclerViewQRs)
        recyclerView.layoutManager = LinearLayoutManager(this)

        qrViewModel.allQRCodes.observe(this) { list ->
            adapter = QRCodeAdapter(this, list)
            recyclerView.adapter = adapter
        }
    }
}