package com.example.praktikum3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout

class Latihan4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_latihan4)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    val etjumlahbebek = findViewById<EditText>(R.id.etjumlahbebek)
    val btnprosesbebek = findViewById<Button>(R.id.btnprosesbebek)
    val linearlayoutbebek = findViewById<LinearLayout>(R.id.linearlayoutbebek)

    btnprosesbebek.setOnClickListener {
        val input = etjumlahbebek.text.toString().toIntOrNull() ?: 0
        val jumlahbebek = input.coerceIn(1, 6)
        linearlayoutbebek.removeAllViews()

        for (i in 1 .. jumlahbebek){
            val imageBebek = ImageView(this)
            imageBebek.setImageResource(R.drawable.duck_svgrepo_com)

            val params = LinearLayout.LayoutParams(150,150)
            params.setMargins(5,5,5,5)
            imageBebek.layoutParams = params

            linearlayoutbebek.addView(imageBebek)
        }
    }
    }
}