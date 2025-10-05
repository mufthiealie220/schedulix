package com.example.jadwalku.adapter

import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.jadwalku.R
import com.example.jadwalku.data.AppDatabase
import com.example.jadwalku.data.entity.Jadwal
import com.example.jadwalku.ui.EditActivity

class JadwalAdapter(
    private var list: MutableList<Jadwal>
) : RecyclerView.Adapter<JadwalAdapter.ViewHolder>() {

    class ViewHolder(view : View): RecyclerView.ViewHolder(view){
        var namaMatkul: TextView = view.findViewById(R.id.nama_jadwal)
        var hari: TextView = view.findViewById(R.id.hari)
        var ruangan: TextView = view.findViewById(R.id.ruangan)
        var waktuMulai: TextView = view.findViewById(R.id.waktu_mulai)
        var waktuSelesai: TextView = view.findViewById(R.id.waktu_selesai)
        var btnEdit: ImageView = view.findViewById(R.id.btn_edit)
        var btnDelete: ImageView = view.findViewById(R.id.btn_delete)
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
        holder.waktuMulai.text = String.format("%02d:%02d", jadwal.waktumulai!! / 60, jadwal.waktumulai!! % 60)
        holder.waktuSelesai.text = String.format("%02d:%02d", jadwal.waktuselesai!! / 60, jadwal.waktuselesai!! % 60)

        // tombol edit
        holder.btnEdit.setOnClickListener {
            val intent = Intent(holder.itemView.context, EditActivity::class.java)
            intent.putExtra("id", jadwal.id)
            holder.itemView.context.startActivity(intent)
        }

        // tombol delete
        holder.btnDelete.setOnClickListener {
            val context = holder.itemView.context
            AlertDialog.Builder(context).apply {
                setTitle("Hapus Jadwal")
                setMessage("Apakah yakin ingin menghapus jadwal '${jadwal.namajadwal}'?")
                setPositiveButton("Ya") { _, _ ->
                    val db = AppDatabase.getInstance(context)
                    db.jadwalDao().delete(jadwal)
                    list.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, list.size)
                }
                setNegativeButton("Batal", null)
            }.show()
        }
    }

    override fun getItemCount(): Int = list.size
}
