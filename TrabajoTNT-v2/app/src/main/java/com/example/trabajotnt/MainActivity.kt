package com.example.trabajotnt

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Habilita diseño de pantalla completa
        setContentView(R.layout.activity_main)
        
        // Ajuste de márgenes para barras del sistema (estado y navegación)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Referencias a los botones del menú principal
        var ej1 = findViewById<Button>(R.id.btnMenuEjercicio1)
        var ej2 = findViewById<Button>(R.id.btnMenuEjercicio2)
        var ej3 = findViewById<Button>(R.id.btnMenuEjercicio3)

        // Navegación hacia el Ejercicio 1
        ej1.setOnClickListener {
            startActivity(Intent(this, Ejercicio1::class.java))
        }
        // Navegación hacia el Ejercicio 2
        ej2.setOnClickListener {
            startActivity(Intent(this, Ejercicio2::class.java))
        }
        // Navegación hacia el Ejercicio 3
        ej3.setOnClickListener {
            startActivity(Intent(this, Ejercicio3::class.java))
        }
    }
}
