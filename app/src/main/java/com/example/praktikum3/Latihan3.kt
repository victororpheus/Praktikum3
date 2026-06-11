package com.example.praktikum3

import android.os.Bundle
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat

class Latihan3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_latihan3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    val spinner = findViewById<Spinner>(R.id.spinner)
    val btproses_lat3 = findViewById<Button>(R.id.btproses_lat3)

    btproses_lat3.setOnClickListener {
        val pilihan =spinner.selectedItem.toString()
        when (pilihan) {
            "Merah" ->
                btproses_lat3.setBackgroundColor(ContextCompat.getColor(this, R.color.merah))
            "Hijau" ->
                btproses_lat3.setBackgroundColor(ContextCompat.getColor(this, R.color.hijau))
            "Biru" ->
                btproses_lat3.setBackgroundColor(ContextCompat.getColor(this, R.color.biru))
        else -> {
            val builder = AlertDialog.Builder(this)
            builder
                .setTitle("Peringatan")
                .setMessage("warna akan direset ke awal, apakah anda yakin?")
                .setPositiveButton("Ok"){
                    dialog, _ ->
                    dialog.dismiss()
                    btproses_lat3.setBackgroundColor((ContextCompat.getColor(this, R.color.purple_500)))
                }
                .setNegativeButton("Batal"){
                    dialog, _ -> dialog.dismiss()
                }
                .show()
        }
        }
    }
    }
}