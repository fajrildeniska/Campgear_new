package com.tugas.campgear.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.tugas.campgear.model.AlatCamping

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "campgear.db"
        private const val DATABASE_VERSION = 2


        const val TABLE_ALAT = "alat_camping"
        const val COL_ID = "id_alat"
        const val COL_KATEGORI = "id_kategori"
        const val COL_NAMA = "nama_alat"
        const val COL_HARGA = "harga"
        const val COL_STOK = "stok"
        const val COL_DESKRIPSI = "deskripsi"
        const val COL_GAMBAR = "gambar"


        const val TABLE_RIWAYAT = "riwayat_penyewaan"
        const val COL_ID_RIWAYAT = "id_riwayat"
        const val COL_TGL_SEWA = "tanggal_sewa"
        const val COL_STATUS = "status_sewa"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createAlatTable = ("CREATE TABLE $TABLE_ALAT (" +
                "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COL_KATEGORI INTEGER, " +
                "$COL_NAMA TEXT, " +
                "$COL_HARGA REAL, " +
                "$COL_STOK INTEGER, " +
                "$COL_DESKRIPSI TEXT, " +
                "$COL_GAMBAR TEXT)")
        db.execSQL(createAlatTable)


        val createRiwayatTable = ("CREATE TABLE $TABLE_RIWAYAT (" +
                "$COL_ID_RIWAYAT INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COL_NAMA TEXT, " +
                "$COL_HARGA REAL, " +
                "$COL_GAMBAR TEXT, " +
                "$COL_TGL_SEWA TEXT, " +
                "$COL_STATUS TEXT)")
        db.execSQL(createRiwayatTable)


        insertDummyData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ALAT")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_RIWAYAT") //
        onCreate(db)
    }

    private fun insertDummyData(db: SQLiteDatabase) {
        val dummyItems = listOf(
            AlatCamping(1, 1, "Tenda Eiger Shaba 4P", 75000.0, 5, "Tenda double layer kapasitas 4 orang, tahan badai hujan.", "img_tenda"),
            AlatCamping(2, 1, "Carrier Consina Tarakan 60L", 35000.0, 8, "Tas gunung kapasitas 60 liter dengan busa tebal nyaman.", "img_carrier"),
            AlatCamping(3, 2, "Cooking Set Nesting Portable", 25000.0, 12, "Alat masak camping praktis anti lengket untuk kebutuhan logistik.", "img_cooking_set"),
            AlatCamping(4, 3, "Kompor Camping Portable", 10000.0, 0, "Kompor windproof portable, menggunakan gas kaleng.", "img_cooking_set")
        )

        for (item in dummyItems) {
            val values = ContentValues().apply {
                put(COL_NAMA, item.namaAlat)
                put(COL_KATEGORI, item.idKategori)
                put(COL_HARGA, item.harga)
                put(COL_STOK, item.stok)
                put(COL_DESKRIPSI, item.deskripsi)
                put(COL_GAMBAR, item.gambar)
            }
            db.insert(TABLE_ALAT, null, values)
        }
    }

    fun getAllAlat(): List<AlatCamping> {
        val list = mutableListOf<AlatCamping>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_ALAT", null)

        if (cursor.moveToFirst()) {
            do {
                list.add(AlatCamping(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_KATEGORI)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_NAMA)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_HARGA)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_STOK)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_DESKRIPSI)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_GAMBAR))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }


    fun insertRiwayat(nama: String, harga: Double, gambar: String, tanggal: String, status: String): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COL_NAMA, nama)
            put(COL_HARGA, harga)
            put(COL_GAMBAR, gambar)
            put(COL_TGL_SEWA, tanggal)
            put(COL_STATUS, status)
        }
        return db.insert(TABLE_RIWAYAT, null, values)
    }


    fun getAllRiwayat(): List<com.tugas.campgear.model.RiwayatModel> {
        val list = mutableListOf<com.tugas.campgear.model.RiwayatModel>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_RIWAYAT ORDER BY $COL_ID_RIWAYAT DESC", null)

        if (cursor.moveToFirst()) {
            do {
                list.add(com.tugas.campgear.model.RiwayatModel(
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_NAMA)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_HARGA)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_GAMBAR)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_TGL_SEWA)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUS))
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }
}