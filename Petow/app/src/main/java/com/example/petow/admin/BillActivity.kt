package com.example.petow.admin
import android.content.Intent
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Bundle
import com.example.petow.R
import android.os.Environment
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

class BillActivity : AppCompatActivity() {
    private lateinit var tvBillDetails: TextView
    private lateinit var btnDownload: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bill)
        tvBillDetails = findViewById(R.id.tvBillDetails)
        btnDownload = findViewById(R.id.btnDownload)

        val name = intent.getStringExtra("name")
        val userId = intent.getStringExtra("userId")
        val bookingId = intent.getStringExtra("bookingId")
        val txnId = intent.getStringExtra("txnId")
        val dateTime = intent.getStringExtra("dateTime")
        val amount = intent.getStringExtra("amount")
        val location = intent.getStringExtra("location")
        val phone = intent.getStringExtra("phone")

        val billText = """
            Name: $name
            User ID: $userId
            Booking ID: $bookingId
            Transaction ID: $txnId
            Date & Time: $dateTime
            Amount: $amount
            Location: $location
            Phone: $phone
        """.trimIndent()

        tvBillDetails.text = billText

        btnDownload.setOnClickListener {
            val pdfDocument = PdfDocument()
            val paint = Paint()


            val pageInfo = PdfDocument.PageInfo.Builder(600, 800, 1).create()
            val page = pdfDocument.startPage(pageInfo)
            val canvas = page.canvas

            paint.textSize = 16f
            paint.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)

            canvas.drawText("Invoice / Bill", 150f, 50f, paint)

            paint.textSize = 14f
            paint.typeface = Typeface.DEFAULT

            canvas.drawText("Name           : ${name}", 10f, 100f, paint)
            canvas.drawText("User ID        : ${userId}", 10f, 130f, paint)
            canvas.drawText("Booking ID     : ${bookingId}", 10f, 160f, paint)
            canvas.drawText("Transaction ID : ${txnId}", 10f, 190f, paint)
            canvas.drawText("Date & Time    : ${dateTime}", 10f, 220f, paint)
            canvas.drawText("Location       : ${location}", 10f, 250f, paint)
            canvas.drawText("Phone          : ${phone}", 10f, 280f, paint)
            canvas.drawText("Amount         : ₹${amount}", 10f, 310f, paint)

            pdfDocument.finishPage(page)

            val fileName = "Bill_${bookingId}.pdf"
            val downloadsDir =
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val file = File(downloadsDir, fileName)

            try {
                val outputStream = FileOutputStream(file)
                pdfDocument.writeTo(outputStream)
                pdfDocument.close()
                outputStream.close()
                Toast.makeText(
                    this@BillActivity,
                    "Bill saved to Downloads: ${file.absolutePath}",
                    Toast.LENGTH_LONG
                ).show()
                baseContext.sendBroadcast(
                    Intent(
                        Intent.ACTION_MEDIA_SCANNER_SCAN_FILE,
                        Uri.fromFile(file)
                    )
                )
            } catch (e: IOException) {
                e.printStackTrace()
                Toast.makeText(this, "Failed to save Bill", Toast.LENGTH_SHORT).show()
            }

        }
    }
}
