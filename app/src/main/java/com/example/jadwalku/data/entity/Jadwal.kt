package com.example.jadwalku.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo


@Entity
data class Jadwal(
    @PrimaryKey(autoGenerate = true) val id: Int? = null,
    @ColumnInfo(name = "Nama_jadwal") val namajadwal: String?,
    @ColumnInfo(name = "Hari") val hari: String?,
    @ColumnInfo(name = "Ruangan") val ruangan: String?,
    @ColumnInfo(name = "Waktu_mulai") val waktumulai: Long?,
    @ColumnInfo(name = "Waktu_selesai") val waktuselesai: Long?
)