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

class Ejercicio3 : AppCompatActivity() {
    // Componentes para ingreso de número y visualización de resultado
    private lateinit var txtNumero: EditText
    private lateinit var txvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio3)
        
        // Ajuste de insets para diseño a pantalla completa
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtNumero = findViewById(R.id.txtEj3Numero)
        txvResultado = findViewById(R.id.txvEj3Resultado)

        var calcular = findViewById<Button>(R.id.btnEj3Calcular)
        var menu = findViewById<Button>(R.id.btnEj3Menu)

        // Botón para volver al menú de inicio
        menu.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Llama a la lógica de negocio al presionar calcular
        calcular.setOnClickListener {
            calcularNumero()
        }
    }

    /**
     * Aplica la regla: < 50 triplica, >= 50 divide por 4.
     */
    fun calcularNumero() {
        val input = txtNumero.text.toString()
        // Validación: no vacío
        if (input.isNotEmpty()) {
            val numero = input.toDoubleOrNull() ?: 0.0
            
            // Solo se permiten números positivos (validación extra)
            if (numero >= 0) {
                //flag
                var menorQue50=false
                // Lógica de decisión
                var resultado=0.0
                if (numero < 50) {
                    resultado= numero * 3
                    menorQue50=true
                } else {
                    resultado=numero / 4
                }

                // Formateo a 2 decimales y muestra del resultado
                val resultadoFormateado = String.format(Locale.US, "%.2f", resultado)
                var detalle = ""
                    txvResultado.text = "Resultado: $resultadoFormateado"
                if(menorQue50){
                    detalle = "En base al numero: $numero \nEl resultado es: \n$numero x 3 = $resultadoFormateado"
                } else {
                    detalle = "En base al numero: $numero \nEl resultado es \n$numero / 4 = $resultadoFormateado"

                }
                txvResultado.text = detalle
                txtNumero.text.clear()
            } else {
                Toast.makeText(this, "El número debe ser positivo", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this,
                "Debe ingresar un número",
                Toast.LENGTH_SHORT).show()
        }
    }
}
