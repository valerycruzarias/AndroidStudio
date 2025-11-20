package com.example.marketonline

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class Register : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Referencias a los elementos del XML
        val volver = findViewById<TextView>(R.id.tvYaTienesCuenta)
        val btnRegistrarse = findViewById<Button>(R.id.btnRegistrarse)
        val etFechaNacimiento = findViewById<EditText>(R.id.etFechaNacimiento)


        // 🔹 Selector de fecha de nacimiento
        etFechaNacimiento.setOnClickListener {
            val calendario = Calendar.getInstance()
            val año = calendario.get(Calendar.YEAR)
            val mes = calendario.get(Calendar.MONTH)
            val dia = calendario.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    val fechaSeleccionada = "%02d/%02d/%04d".format(dayOfMonth, month + 1, year)
                    etFechaNacimiento.setText(fechaSeleccionada)
                },
                año, mes, dia
            )

            // Evitar seleccionar fechas futuras
            datePicker.datePicker.maxDate = System.currentTimeMillis()

            datePicker.show()
        }

        // 🔹 Texto "¿Ya tienes cuenta?" → volver al Login
        volver.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // 🔹 Botón "Registrarse" → ir a la pantalla Home (o la que necesites)
        btnRegistrarse.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
            finish()
        }
    }
}
