package com.tugas.campgear

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tugas.campgear.adapter.RiwayatAdapter
import com.tugas.campgear.database.DatabaseHelper

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val rvRiwayat = findViewById<RecyclerView>(R.id.rvRiwayat)
        rvRiwayat.layoutManager = LinearLayoutManager(this)

        val dbHelper = DatabaseHelper(this)
        val listRiwayat = dbHelper.getAllRiwayat()

        val adapter = RiwayatAdapter(listRiwayat)
        rvRiwayat.adapter = adapter
    }
}