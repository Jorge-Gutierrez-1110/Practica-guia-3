package com.example.practica3guia

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleActivity : AppCompatActivity() {

    // Instancias de los componentes y el objeto (basado en las imágenes)
    private lateinit var datos: TextView
    private lateinit var objProducto: Producto

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)

        // Configuración de márgenes para las barras del sistema (del código que me pegaste)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- LÓGICA DE LAS IMÁGENES ---

        // 1. Asociar instancias con componentes gráficos
        datos = findViewById(R.id.txtDatos)

        // 2. Inicializar instancia del objeto
        objProducto = Producto()

        // 3. Recibir información del Intent
        val infoRecibida = intent.extras

        // 4. Extraer información y colocar en el objeto
        // Se usa !! para forzar el valor (como en la imagen), asegúrate de enviar siempre los datos
        if (infoRecibida != null) {
            objProducto.codigo = infoRecibida.getInt("codigo")
            objProducto.descripcion = infoRecibida.getString("descripcion").toString()
            objProducto.marca = infoRecibida.getString("marca").toString()
            objProducto.talla = infoRecibida.getInt("talla")
            objProducto.costo = infoRecibida.getDouble("costo")
            objProducto.cantidad = infoRecibida.getInt("cantidad")
        }

        // 5. Definir la lógica de la talla (según imagen 3)
        var talla: String? = null
        if (objProducto.talla == 1) talla = "Talla Chica"
        if (objProducto.talla == 2) talla = "Talla Mediana"
        if (objProducto.talla == 3) talla = "Talla Grande"

        // 6. Colocar la información en el TextView
        datos.text = "\nCodigo: ${objProducto.codigo}" +
                "\nDescripcion: " + objProducto.descripcion +
                "\nMarca: " + objProducto.marca +
                "\nTalla: " + talla +
                "\nCosto: " + objProducto.costo +
                "\nCantidad: " + objProducto.cantidad
    }


    fun regresar(view: View) {

        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish() // Es buena práctica cerrar la actividad actual al regresar
    }
}