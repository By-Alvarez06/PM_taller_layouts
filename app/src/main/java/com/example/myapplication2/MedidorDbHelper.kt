package com.example.myapplication2

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// 2. HELPER DE SQLITE
// Esta clase se encarga de crear la base de datos física en el celular y de proveer funciones para guardar y leer.
class MedidorDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        const val DATABASE_NAME = "medidores.db" // Nombre del archivo de base de datos
        const val DATABASE_VERSION = 1
        const val TABLE_NAME = "medidor" // Nombre de la tabla
        const val COLUMN_ID = "id"
        const val COLUMN_CODIGO = "codigo"
        const val COLUMN_CONSUMO = "consumo"
        const val COLUMN_BARRIO = "barrio"
        const val COLUMN_LATITUD = "latitud"
        const val COLUMN_LONGITUD = "longitud"
        const val COLUMN_FECHA = "fecha"
    }

    // Se ejecuta la primera vez que se llama a la base de datos. Crea la tabla.
    override fun onCreate(db: SQLiteDatabase) {
        val createTable = ("CREATE TABLE $TABLE_NAME ("
                + "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "$COLUMN_CODIGO TEXT,"
                + "$COLUMN_CONSUMO TEXT,"
                + "$COLUMN_BARRIO TEXT,"
                + "$COLUMN_LATITUD TEXT,"
                + "$COLUMN_LONGITUD TEXT,"
                + "$COLUMN_FECHA TEXT)")
        db.execSQL(createTable)
    }

    // Se ejecuta si cambias el DATABASE_VERSION, sirve para actualizar la estructura.
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // --- FUNCIÓN PARA GUARDAR UN REGISTRO ---
    fun insertarMedidor(medidor: Medidor): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(COLUMN_CODIGO, medidor.codigo)
        values.put(COLUMN_CONSUMO, medidor.consumo)
        values.put(COLUMN_BARRIO, medidor.barrio)
        values.put(COLUMN_LATITUD, medidor.latitud)
        values.put(COLUMN_LONGITUD, medidor.longitud)
        values.put(COLUMN_FECHA, medidor.fecha)

        // insert() devuelve -1 si hubo un error, o el ID del nuevo registro si fue exitoso
        val success = db.insert(TABLE_NAME, null, values)
        db.close()
        return success
    }

    // --- FUNCIÓN PARA LEER TODOS LOS REGISTROS ---
    fun obtenerTodos(): ArrayList<Medidor> {
        val lista = ArrayList<Medidor>()
        // Seleccionamos todo y ordenamos para que el último agregado salga primero (DESC)
        val selectQuery = "SELECT * FROM $TABLE_NAME ORDER BY $COLUMN_ID DESC"
        val db = this.readableDatabase
        val cursor = db.rawQuery(selectQuery, null)

        // Recorremos el resultado de la base de datos y llenamos nuestra lista
        if (cursor.moveToFirst()) {
            do {
                val medidor = Medidor(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    codigo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CODIGO)),
                    consumo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONSUMO)),
                    barrio = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BARRIO)),
                    latitud = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LATITUD)),
                    longitud = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LONGITUD)),
                    fecha = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA))
                )
                lista.add(medidor)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }
}
