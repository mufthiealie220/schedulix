package com.example.jadwalku.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.jadwalku.data.entity.Jadwal

@Dao
interface JadwalDao {
    @Query("SELECT * FROM jadwal")
     fun getAll(): List<Jadwal>

    @Query("SELECT * FROM jadwal WHERE hari = :hari")
    fun getJadwalByHari(hari: String): List<Jadwal>

    @Insert
    fun insertAll(vararg jadwal: Jadwal)

    @Delete
    fun delete(jadwal: Jadwal)

    @Update
    fun update(jadwal: Jadwal)
}