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
    // Definición de variables para los componentes de la interfaz
    private lateinit var txtMinutos: EditText
    private lateinit var txvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio1)
        
        // Ajuste de insets para evitar que la UI quede bajo las barras del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Vinculación de variables con los IDs del layout XML
        txtMinutos = findViewById(R.id.txtEj1Minutos)
        txvResultado = findViewById(R.id.txvEj1Resultado)

        var calcular = findViewById<Button>(R.id.btnEj1Calcular)
        var menu = findViewById<Button>(R.id.btnEj1Menu)

        // Botón para regresar al menú principal
        menu.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Ejecuta el cálculo al presionar el botón
        calcular.setOnClickListener {
            calcularParquimetro()
        }
    }

    /**
     * Realiza el cálculo del parquímetro basándose en los minutos ingresados.
     */
    fun calcularParquimetro() {
        val input = txtMinutos.text.toString()
        // Validación: el campo no debe estar vacío
        if (input.isNotEmpty()) {
            val minutos = input.toIntOrNull() ?: 0
            var total = 0

            // Lógica: Tarifa base $2850 hasta 25 min, luego $28 por minuto extra
            if (minutos <= 25) {
                total = 2850
            } else {
                val minutosAdicionales = minutos - 25
                total = 2850 + (minutosAdicionales * 28)
            }

            // Muestra el resultado formateado y limpia el campo de entrada
            txvResultado.text = "Total a pagar: $$total CLP"
            txtMinutos.text.clear()
        } else {
            // Notificación si no se ingresaron datos
            Toast.makeText(this,
                "Debe ingresar los minutos",
                Toast.LENGTH_SHORT).show()
        }
    }
}
