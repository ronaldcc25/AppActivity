package com.example.appactivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Home2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home2)

        irVentanaMain()
    }

    fun irVentanaMain(){
        val btn3=findViewById<Button>(R.id.button2)
        btn3.setOnClickListener {
            val irMain = Intent(this, MainActivity::class.java)
            startActivity(irMain)
        }
    }
}