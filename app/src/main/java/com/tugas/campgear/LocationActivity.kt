package com.tugas.campgear

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class LocationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        val btnOpenMaps = findViewById<MaterialButton>(R.id.btnOpenMaps)
        val btnOpenWA = findViewById<MaterialButton>(R.id.btnOpenWA)


        btnOpenMaps.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:-6.917464,107.619122?q=Rental+Camping")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps") //
            startActivity(mapIntent)
        }

        btnOpenWA.setOnClickListener {
            val nomorAdmin = "628123456789" //
            val pesanOtomatis = "Halo Admin CampGear, saya ingin menanyakan perihal ketersediaan alat camping."
            val urlWA = "https://wa.me/$nomorAdmin?text=${Uri.encode(pesanOtomatis)}"

            val waIntent = Intent(Intent.ACTION_VIEW, Uri.parse(urlWA))
            startActivity(waIntent)
        }
    }
}