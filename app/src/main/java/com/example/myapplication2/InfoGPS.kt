package com.example.myapplication2

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

class InfoGPS : AppCompatActivity() {

    private lateinit var fusedLocationProviderClient: FusedLocationProviderClient
    private lateinit var txv_gps: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_info_gps)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this)
        txv_gps = findViewById(R.id.txt_gps_info)

        val btn_gpsInfo = findViewById<Button>(R.id.btn_gpsinfo)
        btn_gpsInfo.setOnClickListener {
            txv_gps.text = "Obteniendo ubicación..."
            findLocation()
        }

        regresar()
    }

    private fun regresar() {
        val btn_regresar = findViewById<Button>(R.id.btn_regresargps)
        btn_regresar.setOnClickListener {
            val regresar = Intent(this, MainActivity::class.java)
            // Se limpian las actividades superiores para no acumular la pila
            regresar.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(regresar)
            finish()
        }
    }

    @androidx.annotation.RequiresPermission(anyOf = ["android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"])
    private fun getLocation() {
        fusedLocationProviderClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                val textoUbicacion = "Lat: ${location.latitude}\nLon: ${location.longitude}"
                Toast.makeText(applicationContext, "Ubicación obtenida", Toast.LENGTH_SHORT).show()
                txv_gps.text = textoUbicacion
            } else {
                txv_gps.text = "No se pudo obtener la ubicación (Active el GPS)"
                Toast.makeText(applicationContext, "Ubicación nula", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener {
            txv_gps.text = "Error al obtener ubicación"
        }
    }

    private fun findLocation() {
        // Verificar que se tengan permisos de ubicación (al menos uno)
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
            && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            // Si no se tienen, se solicitan al usuario
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION),
                101
            )
            return
        }

        // Ya hay permisos, obtener última ubicación conocida
        // Supresión del error porque ya comprobamos los permisos manualmente arriba
        @Suppress("MissingPermission")
        getLocation()
    }

    // Manejo de la respuesta a la solicitud de permisos
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 101) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Si aceptó los permisos, buscamos la ubicación
                findLocation()
            } else {
                Toast.makeText(this, "Permisos de ubicación denegados", Toast.LENGTH_SHORT).show()
                txv_gps.text = "Permiso denegado"
            }
        }
    }
}
