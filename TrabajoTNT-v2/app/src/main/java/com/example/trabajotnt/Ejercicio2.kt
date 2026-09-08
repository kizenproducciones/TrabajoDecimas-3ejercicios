package com.example.trabajotnt

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.util.Locale
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Ejercicio2 : AppCompatActivity() {
    // Variables para capturar los datos de tiempo y distancia
    private lateinit var txtMinutos: EditText
    private lateinit var txtSegundos: EditText
    private lateinit var txtCentesimas: EditText
    private lateinit var txtMetros: EditText
    private lateinit var txvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio2)
        
        // Manejo de márgenes del sistema para diseño edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicialización de componentes de la interfaz
        txtMinutos = findViewById(R.id.txtEj2Minutos)
        txtSegundos = findViewById(R.id.txtEj2Segundos)
        txtCentesimas = findViewById(R.id.txtEj2Centesimas)
        txtMetros = findViewById(R.id.txtEj2Metros)
        txvResultado = findViewById(R.id.txvEj2Resultado)

        var calcular = findViewById<Button>(R.id.btnEj2Calcular)
        var menu = findViewById<Button>(R.id.btnEj2Menu)

        // Regresar al menú principal
        menu.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Calcular velocidad al hacer click
        calcular.setOnClickListener {
            calcularVelocidad()
        }
    }

    /**
     * Convierte los datos de entrada a KM/HR y muestra la velocidad promedio.
     */
    fun calcularVelocidad() {
        val sMin = txtMinutos.text.toString()
        val sSeg = txtSegundos.text.toString()
        val sCen = txtCentesimas.text.toString()
        val sMet = txtMetros.text.toString()

        // Validación: Todos los campos deben estar completos
        if (sMin.isNotEmpty() && sSeg.isNotEmpty() && sCen.isNotEmpty() && sMet.isNotEmpty()) {
            val minutos = sMin.toDoubleOrNull() ?: 0.0
            val segundos = sSeg.toDoubleOrNull() ?: 0.0
            val centesimas = sCen.toDoubleOrNull() ?: 0.0
            val metros = sMet.toDoubleOrNull() ?: 0.0

            // Conversión total a segundos: 1 seg = 100 centésimas
            val tiempoSegundos = (minutos * 60) + segundos + (centesimas / 100)

            // Evitar división por cero
            if (tiempoSegundos > 0) {
                // Conversión: segundos a horas (/3600) y metros a km (/1000)
                val tiempoHoras = tiempoSegundos / 3600
                val distanciaKm = metros / 1000
                val velocidad = distanciaKm / tiempoHoras

                // Detalle del resultado ordenado y didáctico usando los valores ingresados
                val resultadoFormateado = String.format(Locale.US, "%.2f", velocidad)
                val detalle = "En base a la distancia de $sMet metros, los minutos: $sMin, " +
                        "segundos: $sSeg y centésimas: $sCen, el valor promedio es " +
                        "$resultadoFormateado km/hr"
                
                txvResultado.text = detalle

                // Limpieza de campos después del cálculo
                txtMinutos.text.clear()
                txtSegundos.text.clear()
                txtCentesimas.text.clear()
                txtMetros.text.clear()
            } else {
                Toast.makeText(this,
                    "El tiempo debe ser mayor a 0",
                    Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this,
                "Debe completar todos los campos",
                Toast.LENGTH_SHORT).show()
        }
    }
}
