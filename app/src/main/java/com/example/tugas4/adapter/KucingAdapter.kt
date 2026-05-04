package com.example.tugas4.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tugas4.R
import com.example.tugas4.room.Kucing

class KucingAdapter(private val kucingList: List<Kucing>) : RecyclerView.Adapter<KucingAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNamaKucing: TextView = view.findViewById(R.id.tvNamaKucing)
        val tvCatatan: TextView = view.findViewById(R.id.tvCatatan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_kucing, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val kucing = kucingList[position]
        holder.tvNamaKucing.text = kucing.namaKucing
        holder.tvCatatan.text = kucing.catatan
    }

    override fun getItemCount() = kucingList.size
}