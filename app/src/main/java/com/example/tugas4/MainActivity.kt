package com.example.tugas4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tugas4.room.AppDatabase
import com.example.tugas4.room.Kucing
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNamaKucing = findViewById<EditText>(R.id.etNamaKucing)
        val etCatatan = findViewById<EditText>(R.id.etCatatan)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val btnLihatData = findViewById<Button>(R.id.btnLihatData)

        val db = AppDatabase.getDatabase(this)

        btnSimpan.setOnClickListener {
            val namaKucing = etNamaKucing.text.toString().trim()
            val catatan = etCatatan.text.toString().trim()

            if (namaKucing.isEmpty() && catatan.isEmpty()) {
                Toast.makeText(this, "Nama kucing dan catatan tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            CoroutineScope(Dispatchers.IO).launch {
                db.kucingDao().insertKucing(Kucing(namaKucing = namaKucing, catatan = catatan))
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
                    etNamaKucing.text.clear()
                    etCatatan.text.clear()
                }
            }
        }

        btnLihatData.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }
    }
}