package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // --- METODO MODERNO PARA SPLASH SCREEN ---
        installSplashScreen()

        /*
        --- METODO ANTIGUO (Comentado) ---
        // MUY IMPORTANTE: Volver al tema original de la app antes de super.onCreate
        // setTheme(R.style.Theme_MyApplication2)
        */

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
        IrVentanaGPS()
        IrRegistroSQLite()
        configurarEjercicios()
    }

    private fun IrRegistroSQLite() {
        val btnRegistro = findViewById<Button>(R.id.btnRegistroSqlite)
        btnRegistro.setOnClickListener {
            val intent = Intent(this, RegistroMedidorActivity::class.java)
            startActivity(intent)
        }
    }

    private fun IrVentana1() {
        val btn2 = findViewById<Button>(R.id.button2)
        btn2.setOnClickListener {
            val irHome = Intent(this, HOME::class.java)
            startActivity(irHome)
        }
    }

    private fun IrVentanaGPS() {
        val btnGps = findViewById<Button>(R.id.btnInfoGps)
        btnGps.setOnClickListener {
            val irGps = Intent(this, InfoGPS::class.java)
            startActivity(irGps)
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
