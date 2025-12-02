package com.example.mycourse

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class MateriAdapter(private val listMateri: List<Materi>) :
    RecyclerView.Adapter<MateriAdapter.MateriViewHolder>() {

    class MateriViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudul: TextView = itemView.findViewById(R.id.tvJudul)
        val tvDeskripsi: TextView = itemView.findViewById(R.id.tvDeskripsi)
        val tvDurasi: TextView = itemView.findViewById(R.id.tvDurasi)
        val tvTanggal: TextView = itemView.findViewById(R.id.tvTanggal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MateriViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.materi_item, parent, false)
        return MateriViewHolder(view)
    }

    override fun onBindViewHolder(holder: MateriViewHolder, position: Int) {
        val materi = listMateri[position]
        holder.tvJudul.text = materi.judul
        holder.tvDeskripsi.text = materi.deskripsi
        holder.tvDurasi.text = materi.durasi
        holder.tvTanggal.text = materi.tanggal

        holder.itemView.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                materi.judul,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = listMateri.size
}