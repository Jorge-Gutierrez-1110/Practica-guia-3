package com.example.practica3guia

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var codigo: EditText
    private lateinit var descripcion: EditText
    private lateinit var costo: EditText
    private lateinit var cantidad: EditText
    private lateinit var marcas : ListView
    private lateinit var tallas : RadioGroup
    private lateinit var tChica : RadioButton
    private lateinit var tMediana : RadioButton
    private lateinit var tGrande : RadioButton
    private lateinit var objProducto : Producto
    private var marcaSel : String= "Hermes"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inicializar componentes
        codigo = findViewById(R.id.edtCodigo)
        descripcion = findViewById(R.id.edtDescripcion)
        costo = findViewById(R.id.edtCosto)
        cantidad = findViewById(R.id.edtCantidad)
        marcas = findViewById(R.id.ltvMarca)
        tallas = findViewById(R.id.rgpTallas)
        tChica = findViewById(R.id.rbtChica)
        tMediana = findViewById(R.id.rbtMediana)
        tGrande = findViewById(R.id.rbtGrande)
        objProducto = Producto()

        // Configurar lista
        val lstMarcas = listOf("Hermes", "Dior", "Gucci", "Chanel", "Prada")
        val adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, lstMarcas)
        marcas.adapter = adaptador // Sintaxis corregida

        // CORRECCIÓN PRINCIPAL: Usar setOnItemClickListener y 'position'
        marcas.setOnItemClickListener { parent, view, position, id ->
            marcaSel = parent.getItemAtPosition(position).toString()
            Toast.makeText(this, "Marca: $marcaSel", Toast.LENGTH_SHORT).show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // Esta función se llama desde el XML gracias a android:onClick="OnClick"
    fun OnClick(v: View?){
        when(v?.id){
            R.id.ibtnAgregar -> agregar()
            R.id.ibtnMostrar -> mostrar()
            R.id.ibtnLimpiar -> limpiar()
        }
    }

    private fun agregar() {
        // CORRECCIÓN: Validar TODOS los campos para evitar cierres inesperados
        if (codigo.text.isNotEmpty() &&
            descripcion.text.isNotEmpty() &&
            costo.text.isNotEmpty() &&
            cantidad.text.isNotEmpty()) {

            // Agregar los valores al objeto
            objProducto.codigo = codigo.text.toString().toInt()
            objProducto.descripcion = descripcion.text.toString()
            objProducto.marca = marcaSel

            // Lógica de tallas
            objProducto.talla = 0 // Resetear
            if (tChica.isChecked) objProducto.talla = 1
            if (tMediana.isChecked) objProducto.talla = 2
            if (tGrande.isChecked) objProducto.talla = 3

            // Validar si seleccionó talla (opcional pero recomendado)
            if (objProducto.talla == 0) {
                Toast.makeText(this, "Seleccione una talla", Toast.LENGTH_SHORT).show()
                return
            }

            objProducto.costo = costo.text.toString().toDouble()
            objProducto.cantidad = cantidad.text.toString().toInt()

            // Mensaje informativo
            Toast.makeText(this, "Producto registrado.", Toast.LENGTH_LONG).show()

            // Limpiar componentes
            limpiar()
        } else {
            // Mostrar mensaje si falta algún dato
            Toast.makeText(this, "Faltan datos por capturar.", Toast.LENGTH_LONG).show()
        }
    }

    private fun mostrar() {
        // Instancia para lanzar Activity Detalle
        val intent = Intent(this, DetalleActivity::class.java)
        // Agregar los parámetros para enviar a la Activity
        intent.putExtra("codigo", objProducto.codigo)
        intent.putExtra("descripcion", objProducto.descripcion)
        intent.putExtra("marca", objProducto.marca)
        intent.putExtra("talla", objProducto.talla)
        intent.putExtra("costo", objProducto.costo)
        intent.putExtra("cantidad", objProducto.cantidad)
        // Lanzar la Activity
        startActivity(intent)
    }

    private fun limpiar() {
        codigo.text = null
        descripcion.text = null
        costo.text = null
        cantidad.text = null
        tallas.clearCheck()
        codigo.requestFocus()
    }
}