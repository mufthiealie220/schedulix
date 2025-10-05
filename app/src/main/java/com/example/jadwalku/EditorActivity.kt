package com.example.jadwalku

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.jadwalku.data.AppDatabase
import com.example.jadwalku.data.entity.Jadwal

class EditorActivity : AppCompatActivity() {
    private lateinit var namaMatkul: EditText
    private lateinit var hariDropdown: AutoCompleteTextView
    private lateinit var ruangan: EditText
    private lateinit var waktuMulai: TimePicker
    private lateinit var waktuSelesai: TimePicker
    private lateinit var btnSave: Button
    private lateinit var btnBack: ImageButton
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editor)

        namaMatkul = findViewById(R.id.inp_nama_jadwal)
        hariDropdown = findViewById(R.id.inp_hari)
        ruangan = findViewById(R.id.inp_ruangan)
        waktuMulai = findViewById(R.id.inp_waktu_mulai)
        waktuSelesai = findViewById(R.id.inp_waktu_selesai)
        btnSave = findViewById(R.id.btn_save)
        btnBack = findViewById(R.id.btn_back)

        waktuMulai.setIs24HourView(true)
        waktuSelesai.setIs24HourView(true)
        database = AppDatabase.getInstance(applicationContext)

        val hariList = listOf("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu")
        val adapterHari = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, hariList)
        hariDropdown.setAdapter(adapterHari)

        btnBack.setOnClickListener { finish() }

        btnSave.setOnClickListener {
            if (namaMatkul.text.isNotEmpty() && hariDropdown.text.isNotEmpty() && ruangan.text.isNotEmpty()) {
                database.jadwalDao().insertAll(
                    Jadwal(
                        null,
                        namaMatkul.text.toString(),
                        hariDropdown.text.toString(),
                        ruangan.text.toString(),
                        (waktuMulai.hour * 60 + waktuMulai.minute).toLong(),
                        (waktuSelesai.hour * 60 + waktuSelesai.minute).toLong()
                    )
                )
                finish()
            } else {
                Toast.makeText(applicationContext, "Silahkan masukkan data dengan lengkap", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
