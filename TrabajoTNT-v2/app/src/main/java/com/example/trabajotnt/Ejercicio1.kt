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

            // Se calculan los minutos adicionales (si son 25 o menos, será 0)
            val minutosAdicionales = maxOf(0, minutos - 25)

            // Lógica: Tarifa base $2850 hasta 25 min, luego $28 por minuto extra
            val total = 2850 + (minutosAdicionales * 28)

            // Muestra el resultado formateado usando barras invertidas correctas (\\)
            txvResultado.text = "Tarifa Base: 25min = $2850 " +
                    "\nMinutoAdicional = $28 \n" +
                    "Minutos Estacionado = $minutos\n"+
                    "Minutos Adicionales = $minutosAdicionales \n" +
                    "Total = $2850 + ($minutosAdicionales * $28) \n" +
                    "Total a pagar: $$total CLP"

            // Limpia el campo de entrada
            txtMinutos.text.clear()
        } else {
            // Notificación si no se ingresaron datos
            Toast.makeText(this, "Debe ingresar los minutos", Toast.LENGTH_SHORT).show()
        }
    }
}
