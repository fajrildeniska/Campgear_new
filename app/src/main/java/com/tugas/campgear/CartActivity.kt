package com.tugas.campgear

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.tugas.campgear.database.DatabaseHelper // 🌟 Pastikan import ini otomatis masuk

class CartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val btnCheckout = findViewById<MaterialButton>(R.id.btnCheckout)
        btnCheckout.setOnClickListener {

            val tanggalHariIni = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault()).format(java.util.Date())
            val dbHelper = DatabaseHelper(this)
            dbHelper.insertRiwayat(
                "Tenda Eiger Shaba 4P",
                75000.0,
                "img_tenda",
                tanggalHariIni,
                "Diproses 🕒"
            )


            MaterialAlertDialogBuilder(this)
                .setTitle("Transaksi Berhasil! 🤝")
                .setMessage("Kode Booking kamu adalah: CG-9982. Silakan tunjukkan kode ini saat mengambil alat di basecamp.")
                .setPositiveButton("Selesai") { dialog, _ ->
                    dialog.dismiss()
                    finish()
                }
                .show()
        }
    }
}