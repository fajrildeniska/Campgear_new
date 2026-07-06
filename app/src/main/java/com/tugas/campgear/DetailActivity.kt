package com.tugas.campgear

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val txtNama = findViewById<TextView>(R.id.txtDetailNama)
        val txtHarga = findViewById<TextView>(R.id.txtDetailHarga)
        val txtStok = findViewById<TextView>(R.id.txtDetailStok)
        val btnSewa = findViewById<MaterialButton>(R.id.btnKonfirmasiSewa)
        val imgDetailAlat = findViewById<ImageView>(R.id.imgDetailAlat) // Mengarah ke foto besar di atas


        val namaAlat = intent.getStringExtra("NAMA_ALAT") ?: "Alat Camping"
        val hargaAlat = intent.getStringExtra("HARGA_ALAT") ?: "Rp 0"
        val stokAlat = intent.getStringExtra("STOK_ALAT") ?: "Stok: 0 unit tersedia"
        val namaGambar = intent.getStringExtra("GAMBAR_ALAT") ?: "img_tenda" // Default jika kosong


        txtNama.text = namaAlat
        txtHarga.text = hargaAlat

        val imageResId = resources.getIdentifier(namaGambar, "drawable", packageName)
        if (imageResId != 0) {
            imgDetailAlat.setImageResource(imageResId)
        } else {
            imgDetailAlat.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        if (stokAlat.contains("0 unit") || stokAlat.contains("habis") || stokAlat.contains(" 0 ")) {
            txtStok.text = "Stok Habis ❌"
            txtStok.setTextColor(android.graphics.Color.parseColor("#E74C3C")) // Merah
            btnSewa.isEnabled = false
            btnSewa.text = "Tidak Dapat Disewa"
            btnSewa.alpha = 0.5f // Membuat tombol terlihat buram/nonaktif
        } else {
            txtStok.text = stokAlat
            txtStok.setTextColor(android.graphics.Color.parseColor("#2ECC71")) // Hijau
            btnSewa.isEnabled = true
            btnSewa.text = "Sewa Sekarang Juga"
            btnSewa.alpha = 1.0f
        }

        btnSewa.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("Pemesanan Berhasil! 🎉")
                .setMessage("Kamu telah berhasil memesan $namaAlat. Silakan ambil pesananmu langsung di basecamp CampGear.")
                .setPositiveButton("OK") { dialog, _ ->
                    dialog.dismiss()
                    finish() //
                }
                .show()
        }
    }
}