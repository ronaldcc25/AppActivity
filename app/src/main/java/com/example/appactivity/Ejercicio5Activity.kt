package com.example.appactivity

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Ejercicio5Activity : AppCompatActivity() {

    private var primerNumero = 0.0
    private var operador = ""
    private var nuevaEntrada = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ejercicio5)

        val mainView = findViewById<View>(R.id.main)
        val padLeft = mainView.paddingLeft
        val padTop = mainView.paddingTop
        val padRight = mainView.paddingRight
        val padBottom = mainView.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                padLeft + systemBars.left,
                padTop + systemBars.top,
                padRight + systemBars.right,
                padBottom + systemBars.bottom
            )
            insets
        }

        val tvPantalla = findViewById<TextView>(R.id.tvPantalla)

        val botonesNumeros = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )
        for (id in botonesNumeros) {
            val boton = findViewById<Button>(id)
            boton.setOnClickListener {
                val digito = boton.text.toString()
                if (nuevaEntrada || tvPantalla.text.toString() == "0") {
                    tvPantalla.text = digito
                    nuevaEntrada = false
                } else {
                    tvPantalla.append(digito)
                }
            }
        }

        findViewById<Button>(R.id.btnPunto).setOnClickListener {
            if (nuevaEntrada) {
                tvPantalla.text = "0."
                nuevaEntrada = false
            } else if (!tvPantalla.text.contains(".")) {
                tvPantalla.append(".")
            }
        }

        val botonesOperadores = listOf(R.id.btnSuma, R.id.btnResta, R.id.btnMul, R.id.btnDiv)
        for (id in botonesOperadores) {
            val boton = findViewById<Button>(id)
            boton.setOnClickListener {
                primerNumero = tvPantalla.text.toString().toDoubleOrNull() ?: 0.0
                operador = boton.text.toString()
                nuevaEntrada = true
            }
        }

        findViewById<Button>(R.id.btnIgual).setOnClickListener {
            val segundoNumero = tvPantalla.text.toString().toDoubleOrNull() ?: 0.0
            val resultado = when (operador) {
                "+" -> primerNumero + segundoNumero
                "-" -> primerNumero - segundoNumero
                "×" -> primerNumero * segundoNumero
                "÷" -> if (segundoNumero != 0.0) primerNumero / segundoNumero else Double.NaN
                else -> segundoNumero
            }
            tvPantalla.text = if (resultado.isNaN()) {
                "Error"
            } else if (resultado % 1.0 == 0.0) {
                resultado.toLong().toString()
            } else {
                resultado.toString()
            }
            operador = ""
            nuevaEntrada = true
        }

        findViewById<Button>(R.id.btnLimpiar).setOnClickListener {
            tvPantalla.text = "0"
            primerNumero = 0.0
            operador = ""
            nuevaEntrada = true
        }

        findViewById<Button>(R.id.btnRegresar).setOnClickListener {
            finish()
        }
    }
}
