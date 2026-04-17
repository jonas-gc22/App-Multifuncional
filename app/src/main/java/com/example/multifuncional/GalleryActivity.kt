package com.example.multifuncional

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class GalleryActivity : AppCompatActivity() {

    private lateinit var imgSelected: ImageView

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                imgSelected.setImageURI(uri)
                Toast.makeText(this, "Imagen cargada", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No se seleccionó imagen", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        imgSelected = findViewById(R.id.imgSelected)

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        // ✅ Si viene desde CameraActivity con una foto, mostrarla directo
        intent.getStringExtra("PHOTO_URI")?.let { uriString ->
            imgSelected.setImageURI(Uri.parse(uriString))
            Toast.makeText(this, "📸 Foto desde cámara cargada", Toast.LENGTH_SHORT).show()
        }

        // Abrir galería del sistema
        findViewById<View>(R.id.btnOpenGallery).setOnClickListener {
            pickImageLauncher.launch("image/*")
        }
    }
}