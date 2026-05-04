package com.example.tugas4.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kucing")
data class Kucing(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaKucing: String,
    val catatan: String
)