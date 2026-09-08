package com.example.trabajotnt

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var ej1 = findViewById<Button>(R.id.btnMenuEjercicio1)
        var ej2 = findViewById<Button>(R.id.btnMenuEjercicio2)
        var ej3 = findViewById<Button>(R.id.btnMenuEjercicio3)

        ej1.setOnClickListener {
            Toast.makeText(this, "Abriendo Ejercicio 1", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, Ejercicio1::class.java))
            finish()
        }
        ej2.setOnClickListener {
            Toast.makeText(this, "Abriendo Ejercicio 2", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, Ejercicio2::class.java))
            finish()
        }
        ej3.setOnClickListener {
            Toast.makeText(this, "Abriendo Ejercicio 3", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, Ejercicio3::class.java))
            finish()
        }
    }
}
