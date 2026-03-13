package com.example.myapplication.ui

import android.content.Context
import android.graphics.Bitmap
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.QRCodeEntry
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder
import java.io.File
import java.io.FileOutputStream

class QRCodeAdapter(
    private val context: Context,
    private val qrList: List<QRCodeEntry>
) : RecyclerView.Adapter<QRCodeAdapter.QRViewHolder>() {

    inner class QRViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewName: TextView = itemView.findViewById(R.id.textViewName)
        val imageViewQR: ImageView = itemView.findViewById(R.id.imageViewQR)
        val buttonDownload: Button = itemView.findViewById(R.id.buttonDownload)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QRViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_qrcode, parent, false)
        return QRViewHolder(view)
    }

    override fun onBindViewHolder(holder: QRViewHolder, position: Int) {
        val qr = qrList[position]
        holder.textViewName.text = qr.personName

        // Generar QR como Bitmap
        val encoder = BarcodeEncoder()
        val bitmap: Bitmap = encoder.encodeBitmap(qr.qrContent, BarcodeFormat.QR_CODE, 400, 400)
        holder.imageViewQR.setImageBitmap(bitmap)

        // Descargar QR al almacenamiento externo
        holder.buttonDownload.setOnClickListener {
            try {
                val path = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
                val file = File(path, "${qr.personName}_${System.currentTimeMillis()}.png")
                val out = FileOutputStream(file)
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                out.flush()
                out.close()
                Toast.makeText(context, "QR guardado en: ${file.absolutePath}", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                Toast.makeText(context, "Error al guardar QR: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun getItemCount(): Int = qrList.size
}