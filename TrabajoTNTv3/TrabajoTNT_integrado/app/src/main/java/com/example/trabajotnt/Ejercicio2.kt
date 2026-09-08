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

class Ejercicio2 : AppCompatActivity() {
    private lateinit var txtMinutos: EditText
    private lateinit var txtSegundos: EditText
    private lateinit var txtCentesimas: EditText
    private lateinit var txtMetros: EditText
    private lateinit var txvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtMinutos = findViewById(R.id.txtEj2Minutos)
        txtSegundos = findViewById(R.id.txtEj2Segundos)
        txtCentesimas = findViewById(R.id.txtEj2Centesimas)
        txtMetros = findViewById(R.id.txtEj2Metros)
        txvResultado = findViewById(R.id.txvEj2Resultado)

        var calcular = findViewById<Button>(R.id.btnEj2Calcular)
        var menu = findViewById<Button>(R.id.btnEj2Menu)

        menu.setOnClickListener {
            Toast.makeText(this, "Volviendo al menú principal", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        calcular.setOnClickListener {
            calcularVelocidad()
        }
    }

    fun calcularVelocidad() {
        if(!txtMinutos.text.isEmpty() && !txtSegundos.text.isEmpty()
            && !txtCentesimas.text.isEmpty() && !txtMetros.text.isEmpty()) {

            var minutosTexto = txtMinutos.text.toString()
            var segundosTexto = txtSegundos.text.toString()
            var centesimasTexto = txtCentesimas.text.toString()
            var metrosTexto = txtMetros.text.toString()

            var minutos = minutosTexto.toDouble()
            var segundos = segundosTexto.toDouble()
            var centesimas = centesimasTexto.toDouble()
            var metros = metrosTexto.toDouble()

            var tiempoSegundos = (minutos * 60) + segundos + (centesimas / 100)

            if(tiempoSegundos > 0 && metros >= 0) {
                var tiempoHoras = tiempoSegundos / 3600
                var distanciaKm = metros / 1000
                var velocidad = distanciaKm / tiempoHoras
                var velocidadFormateada = "%.2f".format(velocidad)

                txvResultado.text =
                    "DATOS INGRESADOS\n" +
                    "Minutos: " + minutosTexto + "\n" +
                    "Segundos: " + segundosTexto + "\n" +
                    "Centésimas: " + centesimasTexto + "\n" +
                    "Distancia: " + metrosTexto + " m\n\n" +
                    "CONVERSIÓN\n" +
                    "Tiempo total: " + "%.2f".format(tiempoSegundos) + " s\n" +
                    "Distancia: " + "%.3f".format(distanciaKm) + " km\n\n" +
                    "RESULTADO\n" +
                    "Velocidad promedio: " + velocidadFormateada + " km/hr"

                Toast.makeText(this,
                    "Velocidad calculada correctamente",
                    Toast.LENGTH_SHORT).show()

                txtMinutos.text.clear()
                txtSegundos.text.clear()
                txtCentesimas.text.clear()
                txtMetros.text.clear()
            } else {
                Toast.makeText(this,
                    "El tiempo debe ser mayor a 0 y la distancia no puede ser negativa",
                    Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this,
                "Debe completar todos los campos",
                Toast.LENGTH_SHORT).show()
        }
    }
}
