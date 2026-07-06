package com.tugas.campgear.model

data class AlatCamping(
    val idAlat: Int = 0,
    val idKategori: Int,
    val namaAlat: String,
    val harga: Double,
    val stok: Int,
    val deskripsi: String,
    val gambar: String // Menyimpan nama drawable atau path gambar
)