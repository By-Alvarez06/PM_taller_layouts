package com.example.myapplication2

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
        enableEdgeToEdge()
        // 1. Primero cargamos el layout
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 2. Después de setContentView ya podemos buscar el botón y asignarle la acción
        IrVentana1()
        configurarEjercicios()
    }

    private fun IrVentana1() {
        val btn2 = findViewById<Button>(R.id.button2)
        btn2.setOnClickListener {
            val irHome = Intent(this, HOME::class.java)
            startActivity(irHome)
        }
    }

    private fun configurarEjercicios() {
        val btnEjercicio1 = findViewById<Button>(R.id.btnEjercicio1)
        btnEjercicio1.setOnClickListener {
            startActivity(Intent(this, Ejercicio1Activity::class.java))
        }

        val btnEjercicio2 = findViewById<Button>(R.id.btnEjercicio2)
        btnEjercicio2.setOnClickListener {
            startActivity(Intent(this, Ejercicio2Activity::class.java))
        }

        val btnEjercicio3 = findViewById<Button>(R.id.btnEjercicio3)
        btnEjercicio3.setOnClickListener {
            startActivity(Intent(this, Ejercicio3Activity::class.java))
        }

        val btnEjercicio4 = findViewById<Button>(R.id.btnEjercicio4)
        btnEjercicio4.setOnClickListener {
            startActivity(Intent(this, Ejercicio4Activity::class.java))
        }

        val btnEjercicio5 = findViewById<Button>(R.id.btnEjercicio5)
        btnEjercicio5.setOnClickListener {
            startActivity(Intent(this, Ejercicio5Activity::class.java))
        }
    }
}
