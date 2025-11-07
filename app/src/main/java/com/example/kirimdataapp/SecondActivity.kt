package com.example.kirimdataapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textResult = findViewById<TextView>(R.id.textResult)
        val buttonBack = findViewById<Button>(R.id.buttonBack)

        // Ambil data dari Intent
        val name = intent.getStringExtra("USER_NAME")
        textResult.text = "Halo, $name! Selamat datang 👋"

        // Tombol kembali
        buttonBack.setOnClickListener {
            finish()
        }
    }
}
