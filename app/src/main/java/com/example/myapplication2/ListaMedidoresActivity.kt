package com.example.myapplication2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// 8. LÓGICA DE LA LISTA
class ListaMedidoresActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_medidores)

        // Configuramos la lista en pantalla
        val rvMedidores = findViewById<RecyclerView>(R.id.rvMedidores)
        rvMedidores.layoutManager = LinearLayoutManager(this)

        // 1. Instanciamos la base de datos
        val dbHelper = MedidorDbHelper(this)

        // 2. Extraemos todos los registros guardados
        val listaGuardada = dbHelper.obtenerTodos()

        // 3. Pasamos los registros al Adaptador para que los dibuje
        val adapter = MedidorAdapter(listaGuardada)
        rvMedidores.adapter = adapter
    }
}
