package com.tugas.campgear.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tugas.campgear.DetailActivity
import com.tugas.campgear.R
import com.tugas.campgear.model.AlatCamping
import java.text.NumberFormat
import java.util.Locale

class AlatAdapter(private var list: List<AlatCamping>) : RecyclerView.Adapter<AlatAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nama: TextView = view.findViewById(R.id.txtNamaAlat)
        val harga: TextView = view.findViewById(R.id.txtHargaAlat)
        val stok: TextView = view.findViewById(R.id.txtStokAlat)
        val btnSewa: View = view.findViewById(R.id.btnSewa)
        val imgAlat: ImageView = view.findViewById(R.id.imgAlat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_alat, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.nama.text = item.namaAlat


        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        val stringHargaDiformat = "${formatRupiah.format(item.harga)} / hari"
        val stringStokDiformat = "Stok: ${item.stok} unit tersedia"

        holder.harga.text = stringHargaDiformat
        holder.stok.text = stringStokDiformat


        val context = holder.itemView.context
        val imageResId = context.resources.getIdentifier(item.gambar, "drawable", context.packageName)

        if (imageResId != 0) {
            holder.imgAlat.setImageResource(imageResId)
        } else {

            holder.imgAlat.setImageResource(android.R.drawable.ic_menu_gallery)
        }


        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra("NAMA_ALAT", item.namaAlat)
                putExtra("HARGA_ALAT", stringHargaDiformat)
                putExtra("STOK_ALAT", stringStokDiformat)
                putExtra("GAMBAR_ALAT", item.gambar)
            }
            context.startActivity(intent)
        }


        holder.btnSewa.setOnClickListener {
            com.google.android.material.dialog.MaterialAlertDialogBuilder(holder.itemView.context)
                .setTitle("Pemesanan Berhasil! 🎉")
                .setMessage("Alat camping ${item.namaAlat} telah berhasil dipesan. Silakan ambil di basecamp terdekat dengan menunjukkan bukti transaksi.")
                .setPositiveButton("Selesai") { dialog, _ ->
                    dialog.dismiss()
                }
                .setBackground(android.graphics.drawable.ColorDrawable(android.graphics.Color.parseColor("#F4F6F4")))
                .show()
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateData(newList: List<AlatCamping>) {
        this.list = newList
        notifyDataSetChanged()
    }
}