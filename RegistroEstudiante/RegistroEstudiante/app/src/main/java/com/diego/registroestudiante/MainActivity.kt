package com.diego.registroestudiante

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    private lateinit var txtNombre: EditText
    private lateinit var txtCarrera: EditText
    private lateinit var txtCurso: EditText
    private lateinit var btnGuardar: Button

    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        txtNombre = findViewById(R.id.txtNombre)
        txtCarrera = findViewById(R.id.txtCarrera)
        txtCurso = findViewById(R.id.txtCurso)
        btnGuardar = findViewById(R.id.btnGuardar)

        // Conexión a Firebase
        database = FirebaseDatabase.getInstance().getReference("Estudiantes")

        btnGuardar.setOnClickListener {

            val nombre = txtNombre.text.toString()
            val carrera = txtCarrera.text.toString()
            val curso = txtCurso.text.toString()

            if (nombre.isEmpty() || carrera.isEmpty() || curso.isEmpty()) {

                Toast.makeText(
                    this,
                    "Complete todos los campos",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val estudiante = Estudiante(
                    nombre,
                    carrera,
                    curso
                )

                val id = database.push().key!!

                database.child(id).setValue(estudiante)
                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Estudiante registrado",
                            Toast.LENGTH_SHORT
                        ).show()

                        txtNombre.setText("")
                        txtCarrera.setText("")
                        txtCurso.setText("")
                    }
                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Error al guardar",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            }
        }
    }
}