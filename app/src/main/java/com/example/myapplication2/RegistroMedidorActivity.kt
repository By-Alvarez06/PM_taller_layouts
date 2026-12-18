package com.example.myapplication2

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// 4. LÓGICA DEL FORMULARIO Y GPS
class RegistroMedidorActivity : AppCompatActivity() {

    private lateinit var dbHelper: MedidorDbHelper
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    // Variables para guardar las coordenadas hasta el momento de darle a "Guardar"
    private var latitudActual: String = "0.0"
    private var longitudActual: String = "0.0"
    private lateinit var tvGpsCoords: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro_medidor)

        dbHelper = MedidorDbHelper(this)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        val etCodigo = findViewById<EditText>(R.id.etCodigo)
        val etConsumo = findViewById<EditText>(R.id.etConsumo)
        val etBarrio = findViewById<EditText>(R.id.etBarrio)
        tvGpsCoords = findViewById(R.id.tvGpsCoords)

        // Acción del botón GPS
        val btnObtenerGps = findViewById<Button>(R.id.btnObtenerGps)
        btnObtenerGps.setOnClickListener {
            obtenerUbicacion()
        }

        // Acción de Guardar Registro
        val btnGuardar = findViewById<Button>(R.id.btnGuardarMedidor)
        btnGuardar.setOnClickListener {
            val codigo = etCodigo.text.toString()
            val consumo = etConsumo.text.toString()
            val barrio = etBarrio.text.toString()

            if (codigo.isNotEmpty() && consumo.isNotEmpty() && barrio.isNotEmpty()) {
                // Obtenemos la fecha actual y la formateamos a Ej: 12-12-2026
                val sdf = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
                val fechaActual = sdf.format(Date())

                // Empaquetamos en nuestro modelo de datos
                val medidor = Medidor(
                    codigo = codigo,
                    consumo = consumo,
                    barrio = barrio,
                    latitud = latitudActual,
                    longitud = longitudActual,
                    fecha = fechaActual
                )

                // Insertamos en la Base de Datos SQLite
                val status = dbHelper.insertarMedidor(medidor)
                if (status > -1) {
                    Toast.makeText(this, "Registro guardado correctamente", Toast.LENGTH_SHORT).show()
                    // Limpiamos los campos
                    etCodigo.text.clear()
                    etConsumo.text.clear()
                    etBarrio.text.clear()
                    tvGpsCoords.text = "Lat: --\nLon: --"
                    latitudActual = "0.0"
                    longitudActual = "0.0"
                } else {
                    Toast.makeText(this, "Error al guardar en SQLite", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Llene todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        // Acción para ir a la pantalla de lista
        val btnVerLista = findViewById<Button>(R.id.btnVerLista)
        btnVerLista.setOnClickListener {
            startActivity(Intent(this, ListaMedidoresActivity::class.java))
        }
    }

    // Funciones del GPS re-utilizando lo aprendido anteriormente
    @androidx.annotation.RequiresPermission(anyOf = ["android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"])
    private fun getLocation() {
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                latitudActual = location.latitude.toString()
                longitudActual = location.longitude.toString()
                tvGpsCoords.text = "Lat: $latitudActual\nLon: $longitudActual"
                Toast.makeText(this, "GPS Capturado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Active la ubicación en su dispositivo", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun obtenerUbicacion() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 102)
            return
        }
        @Suppress("MissingPermission")
        getLocation()
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 102 && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            obtenerUbicacion()
        }
    }
}
