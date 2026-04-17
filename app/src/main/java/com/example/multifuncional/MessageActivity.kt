package com.example.multifuncional

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class MessageActivity : AppCompatActivity() {

    private lateinit var editMessage: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_message)

        editMessage = findViewById(R.id.editMessage)

        // ✅ Botón volver al inicio
        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        // Botón Toast
        findViewById<View>(R.id.btnShowToast).setOnClickListener {
            val msg = editMessage.text.toString().trim()
            if (msg.isNotEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Por favor escribe un mensaje", Toast.LENGTH_SHORT).show()
            }
        }

        // Botón Snackbar
        findViewById<View>(R.id.btnShowSnackbar).setOnClickListener { view ->
            val msg = editMessage.text.toString().trim()
            if (msg.isNotEmpty()) {
                Snackbar.make(view, msg, Snackbar.LENGTH_LONG)
                    .setAction("OK") { }
                    .show()
            } else {
                Snackbar.make(view, "Por favor escribe un mensaje", Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}