package com.example.praktikum3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener

class Latihan6 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_latihan6)
        setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

            val bt_proses = findViewById<Button>(R.id.bt_proses)
            val et_nim = findViewById<EditText>(R.id.et_nim)
            val et_nama = findViewById<EditText>(R.id.et_nama)
            val et_kelas = findViewById<EditText>(R.id.et_kelas)
            val et_hasil = findViewById<EditText>(R.id.et_hasil)

        bt_proses.setOnClickListener {
            et_hasil.setText(et_nim.text.toString() + ",\n" + et_nama.text.toString() + ",\n" + et_kelas.text.toString())
        }
    }
}