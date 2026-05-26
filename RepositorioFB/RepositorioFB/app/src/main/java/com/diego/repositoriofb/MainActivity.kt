package com.diego.repositoriofb

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    private lateinit var spinSeccion: Spinner
    private lateinit var spinArea: Spinner
    private lateinit var edtTema: EditText
    private lateinit var btnRegistrar: Button

    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinSeccion = findViewById(R.id.spinseccion)
        spinArea = findViewById(R.id.spinarea)
        edtTema = findViewById(R.id.edtTema)
        btnRegistrar = findViewById(R.id.btnRegistrar)

        database = FirebaseDatabase.getInstance().reference

        cargarSpinners()

        btnRegistrar.setOnClickListener {
            registrarClase()
        }
    }

    private fun cargarSpinners() {

        ArrayAdapter.createFromResource(
            this,
            R.array.seccion,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinSeccion.adapter = adapter
        }

        ArrayAdapter.createFromResource(
            this,
            R.array.asignaturas,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinArea.adapter = adapter
        }
    }

    private fun registrarClase() {

        val seccion = spinSeccion.selectedItem.toString()
        val asignatura = spinArea.selectedItem.toString()
        val tema = edtTema.text.toString()

        if (tema.isEmpty()) {
            Toast.makeText(this, "Ingrese un tema", Toast.LENGTH_SHORT).show()
            return
        }

        val id = database.push().key!!

        val clase = Clase(seccion, asignatura, tema)

        database.child("clases")
            .child(id)
            .setValue(clase)
            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Clase registrada correctamente",
                    Toast.LENGTH_SHORT
                ).show()

                edtTema.setText("")
            }
            .addOnFailureListener {

                Toast.makeText(
                    this,
                    "Error al registrar",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }
}