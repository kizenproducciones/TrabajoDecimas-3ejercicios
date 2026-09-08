package com.example.trabajotnt

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Ejercicio1 : AppCompatActivity() {
    private lateinit var txtMinutos: EditText
    private lateinit var txvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio1)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtMinutos = findViewById(R.id.txtEj1Minutos)
        txvResultado = findViewById(R.id.txvEj1Resultado)

        var calcular = findViewById<Button>(R.id.btnEj1Calcular)
        var menu = findViewById<Button>(R.id.btnEj1Menu)

        menu.setOnClickListener {
            Toast.makeText(this, "Volviendo al menú principal", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        calcular.setOnClickListener {
            calcularParquimetro()
        }
    }

    fun calcularParquimetro() {
        if(!txtMinutos.text.isEmpty()) {
            var minutos = txtMinutos.text.toString().toInt()

            if(minutos >= 0) {
                var total = 0
                var minutosAdicionales = 0
                var costoAdicional = 0

                if(minutos <= 25) {
                    total = 2850
                } else {
                    minutosAdicionales = minutos - 25
                    costoAdicional = minutosAdicionales * 28
                    total = 2850 + costoAdicional
                }

                txvResultado.text =
                    "DATOS INGRESADOS\n" +
                    "Minutos estacionado: " + minutos.toString() + " min\n\n" +
                    "DETALLE DEL CÁLCULO\n" +
                    "Tarifa base: $2850\n" +
                    "Minutos adicionales: " + minutosAdicionales.toString() + "\n" +
                    "Costo adicional: $" + costoAdicional.toString() + "\n\n" +
                    "RESULTADO\n" +
                    "Total a pagar: $" + total.toString() + " CLP"

                Toast.makeText(this,
                    "Cálculo realizado correctamente",
                    Toast.LENGTH_SHORT).show()

                txtMinutos.text.clear()
            } else {
                Toast.makeText(this,
                    "Los minutos no pueden ser negativos",
                    Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this,
                "Debe ingresar los minutos",
                Toast.LENGTH_SHORT).show()
        }
    }
}
