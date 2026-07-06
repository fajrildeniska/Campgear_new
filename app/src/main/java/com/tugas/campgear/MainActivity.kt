package com.tugas.campgear

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tugas.campgear.adapter.AlatAdapter
import com.tugas.campgear.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: AlatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvAlat = findViewById<RecyclerView>(R.id.rvAlat)
        rvAlat.layoutManager = LinearLayoutManager(this)

        adapter = AlatAdapter(emptyList())
        rvAlat.adapter = adapter

        val btnKeKeranjang = findViewById<ImageView>(R.id.btnKeKeranjang)
        btnKeKeranjang.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        val btnKeProfil = findViewById<ImageView>(R.id.btnKeProfil)
        btnKeProfil.setOnClickListener {
            val intent = Intent(this, LocationActivity::class.java)
            startActivity(intent)
        }

        val btnKeRiwayat = findViewById<ImageView>(R.id.btnKeRiwayat)
        btnKeRiwayat.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }

        viewModel.listAlat.observe(this) { dataAlat ->
            adapter.updateData(dataAlat)
        }

        viewModel.fetchAlatCamping()
    }
}