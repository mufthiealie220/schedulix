package com.example.jadwalku.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.jadwalku.R
import com.example.jadwalku.data.entity.Jadwal

class JadwalHomeAdapter(
    private var list: MutableList<Jadwal>
) : RecyclerView.Adapter<JadwalHomeAdapter.ViewHolder>() {

    class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        var namaMatkul: TextView = view.findViewById(R.id.nama_jadwal)
        var hari: TextView = view.findViewById(R.id.hari)
        var ruangan: TextView = view.findViewById(R.id.ruangan)
        var waktuMulai: TextView = view.findViewById(R.id.waktu_mulai)
        var waktuSelesai: TextView = view.findViewById(R.id.waktu_selesai)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.row_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val jadwal = list[position]

        holder.namaMatkul.text = jadwal.namajadwal
        holder.hari.text = jadwal.hari
        holder.ruangan.text = jadwal.ruangan
        holder.waktuMulai.text = convertMinutesTo24Hour(jadwal.waktumulai ?: 0)
        holder.waktuSelesai.text = convertMinutesTo24Hour(jadwal.waktuselesai ?: 0)

        // sembunyikan tombol edit/delete
        holder.itemView.findViewById<View>(R.id.btn_edit)?.visibility = View.GONE
        holder.itemView.findViewById<View>(R.id.btn_delete)?.visibility = View.GONE
    }

    override fun getItemCount(): Int = list.size

    private fun convertMinutesTo24Hour(minutes: Long): String {
        val jam = (minutes / 60).toInt()
        val menit = (minutes % 60).toInt()
        return String.format("%02d.%02d", jam, menit)
    }
}
