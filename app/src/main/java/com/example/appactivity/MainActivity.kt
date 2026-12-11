package com.example.appactivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        configurarBotones()
    }

    fun configurarBotones() {
        val btn1 = findViewById<Button>(R.id.button3)
        btn1.setOnClickListener {
            startActivity(Intent(this, Ejercicio1Activity::class.java))
        }

        val btn2 = findViewById<Button>(R.id.button)
        btn2.setOnClickListener {
            startActivity(Intent(this, Ejercicio2Activity::class.java))
        }

        val btn3 = findViewById<Button>(R.id.button4)
        btn3.setOnClickListener {
            startActivity(Intent(this, Ejercicio3Activity::class.java))
        }

        val btn4 = findViewById<Button>(R.id.button5)
        btn4.setOnClickListener {
            startActivity(Intent(this, Ejercicio4Activity::class.java))
        }

        val btn5 = findViewById<Button>(R.id.button6)
        btn5.setOnClickListener {
            startActivity(Intent(this, Ejercicio5Activity::class.java))
        }
    }
}
