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

class Ejercicio3 : AppCompatActivity() {
    private lateinit var txtNumero: EditText
    private lateinit var txvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtNumero = findViewById(R.id.txtEj3Numero)
        txvResultado = findViewById(R.id.txvEj3Resultado)

        var calcular = findViewById<Button>(R.id.btnEj3Calcular)
        var menu = findViewById<Button>(R.id.btnEj3Menu)

        menu.setOnClickListener {
            Toast.makeText(this, "Volviendo al menú principal", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        calcular.setOnClickListener {
            calcularNumero()
        }
    }

    fun calcularNumero() {
        if(!txtNumero.text.isEmpty()) {
            var numeroTexto = txtNumero.text.toString()
            var numero = numeroTexto.toDouble()
            var resultado = 0.0
            var operacion = ""

            if(numero < 50) {
                resultado = numero * 3
                operacion = "Se triplica porque es menor a 50"
            } else {
                resultado = numero / 4
                operacion = "Se divide por 4 porque es mayor o igual a 50"
            }

            var resultadoFormateado = "%.2f".format(resultado)

            txvResultado.text =
                "DATOS INGRESADOS\n" +
                "Número: " + numeroTexto + "\n\n" +
                "OPERACIÓN\n" +
                operacion + "\n\n" +
                "RESULTADO\n" +
                resultadoFormateado

            Toast.makeText(this,
                "Operación realizada correctamente",
                Toast.LENGTH_SHORT).show()

            txtNumero.text.clear()
        } else {
            Toast.makeText(this,
                "Debe ingresar un número",
                Toast.LENGTH_SHORT).show()
        }
    }
}
