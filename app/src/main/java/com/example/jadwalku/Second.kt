package com.example.jadwalku

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.jadwalku.adapter.JadwalAdapter
import com.example.jadwalku.data.AppDatabase
import com.example.jadwalku.data.entity.Jadwal

class Second : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private var list = mutableListOf<Jadwal>()
    private lateinit var adapter: JadwalAdapter
    private lateinit var database: AppDatabase

    // urutan hari manual
    private val urutanHari = listOf("Senin","Selasa","Rabu","Kamis","Jumat","Sabtu","Minggu")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.reycycler_view)

        database = AppDatabase.getInstance(requireContext().applicationContext)
        adapter = JadwalAdapter(list)

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.addItemDecoration(
            DividerItemDecoration(requireContext(), LinearLayoutManager.VERTICAL)
        )
    }

    override fun onResume() {
        super.onResume()
        getData()
    }

    @Suppress("NotifyDataSetChanged")
    private fun getData() {
        list.clear()
        list.addAll(database.jadwalDao().getAll())

        // urutkan berdasarkan hari (bukan abjad)
        list.sortBy { urutanHari.indexOf(it.hari) }

        adapter.notifyDataSetChanged()
    }
}
