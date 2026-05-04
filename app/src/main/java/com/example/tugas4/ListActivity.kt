package com.example.tugas4

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tugas4.adapter.KucingAdapter
import com.example.tugas4.room.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val rvKucing = findViewById<RecyclerView>(R.id.rvKucing)
        rvKucing.layoutManager = LinearLayoutManager(this)

        val btnKembali = findViewById<Button>(R.id.btnKembali)
        btnKembali.setOnClickListener {
            finish()
        }

        val db = AppDatabase.getDatabase(this)

        CoroutineScope(Dispatchers.IO).launch {
            val dataKucing = db.kucingDao().getAllKucing()
            withContext(Dispatchers.Main) {
                val adapter = KucingAdapter(dataKucing)
                rvKucing.adapter = adapter
            }
        }
    }
}