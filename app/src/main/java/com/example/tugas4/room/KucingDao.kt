package com.example.tugas4.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface KucingDao {
    @Insert
    fun insertKucing(kucing: Kucing)

    @Query("SELECT * FROM kucing ORDER BY id DESC")
    fun getAllKucing(): List<Kucing>
}