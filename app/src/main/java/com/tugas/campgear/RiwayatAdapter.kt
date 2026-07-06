package com.tugas.campgear.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tugas.campgear.R
import com.tugas.campgear.model.RiwayatModel
import java.text.NumberFormat
import java.util.Locale

class RiwayatAdapter(private val list: List<RiwayatModel>) : RecyclerView.Adapter<RiwayatAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgRiwayat)
        val nama: TextView = view.findViewById(R.id.txtRiwayatNama)
        val tanggal: TextView = view.findViewById(R.id.txtRiwayatTanggal)
        val harga: TextView = view.findViewById(R.id.txtRiwayatHarga)
        val status: TextView = view.findViewById(R.id.txtRiwayatStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_riwayat, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.nama.text = item.namaAlat
        holder.tanggal.text = "Tanggal: ${item.tanggalSewa}"
        holder.status.text = item.statusSewa

        val formatRupiah = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
        holder.harga.text = formatRupiah.format(item.harga)

        val context = holder.itemView.context
        val imageResId = context.resources.getIdentifier(item.gambar, "drawable", context.packageName)
        if (imageResId != 0) {
            holder.img.setImageResource(imageResId)
        } else {
            holder.img.setImageResource(android.R.drawable.ic_menu_gallery)
        }
    }

    override fun getItemCount(): Int = list.size
}