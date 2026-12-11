package com.example.appactivity

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Ejercicio3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ejercicio3)

        val mainView = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etClave = findViewById<EditText>(R.id.etClave)
        val cbRecordarme = findViewById<CheckBox>(R.id.cbRecordarme)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)
        val btnCancelar = findViewById<Button>(R.id.btnCancelar)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnIngresar.setOnClickListener {
            val correo = etCorreo.text.toString().trim()
            if (correo.isEmpty()) {
                Toast.makeText(this, "Ingresa tu correo", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Bienvenido $correo", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancelar.setOnClickListener {
            etCorreo.text.clear()
            etClave.text.clear()
            cbRecordarme.isChecked = false
        }

        btnRegresar.setOnClickListener {
            finish()
        }
    }
}
