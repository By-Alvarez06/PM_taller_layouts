package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class HOME : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Cargamos el diseño de la ventana Home
        setContentView(R.layout.activity_home)

        VolverMain()
    }

    private fun VolverMain() {
        val btn1 = findViewById<Button>(R.id.button1)
        btn1.setOnClickListener {
            // Forma 1: Usando Intent como lo tenías
            // val irMain = Intent(this, MainActivity::class.java)
            // startActivity(irMain)

            // Forma 2 (recomendada): Simplemente cerrar esta ventana para volver atrás
            finish()
        }
    }
}
