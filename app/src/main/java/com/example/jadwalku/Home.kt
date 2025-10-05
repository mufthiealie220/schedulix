package com.example.jadwalku

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.jadwalku.adapter.JadwalHomeAdapter
import com.example.jadwalku.data.AppDatabase
import com.example.jadwalku.data.entity.Jadwal
import java.text.SimpleDateFormat
import java.util.*

class Home : Fragment() {

    private lateinit var tvHari: TextView
    private lateinit var tvTanggal: TextView
    private lateinit var tvWaktu: TextView
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: JadwalHomeAdapter
    private lateinit var database: AppDatabase
    private var list = mutableListOf<Jadwal>()

    private val handler = Handler(Looper.getMainLooper())
    private val updateTimeRunnable = object : Runnable {
        override fun run() {
            updateDateTime()
            handler.postDelayed(this, 1000) // update setiap detik
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?

    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        tvHari = view.findViewById(R.id.tvHari)
        tvTanggal = view.findViewById(R.id.tvTanggal)
        tvWaktu = view.findViewById(R.id.tvWaktu)
        recyclerView = view.findViewById(R.id.recycler_view)

        database = AppDatabase.getInstance(requireContext())
        adapter = JadwalHomeAdapter(list)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.addItemDecoration(DividerItemDecoration(requireContext(), LinearLayoutManager.VERTICAL))

        return view
    }

    override fun onResume() {
        super.onResume()
        handler.post(updateTimeRunnable)
        loadJadwalHariIni()
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(updateTimeRunnable)
    }

    private fun updateDateTime() {
        val calendar = Calendar.getInstance()

        // Hari (Senin, Selasa, ...)
        val hariFormat = SimpleDateFormat("EEEE", Locale("id", "ID"))
        val hari = hariFormat.format(calendar.time)
        tvHari.text = hari

        // Tanggal, Bulan, Tahun
        val tanggalFormat = SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID"))
        tvTanggal.text = tanggalFormat.format(calendar.time)

        // Jam:Menit format 24 jam, titik
        val waktuFormat = SimpleDateFormat("HH.mm", Locale("id"))
        tvWaktu.text = waktuFormat.format(calendar.time)

        // reload data setiap detik supaya realtime
        loadJadwalHariIni()
    }

    private fun loadJadwalHariIni() {
        val hariSekarang = tvHari.text.toString()
        val jadwalHariIni = database.jadwalDao().getJadwalByHari(hariSekarang)
        list.clear()
        list.addAll(jadwalHariIni)
        adapter.notifyDataSetChanged()
    }


}
