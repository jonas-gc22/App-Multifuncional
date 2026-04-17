package com.example.multifuncional

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Cards usan View.setOnClickListener (MaterialCardView es un View)
        findViewById<View>(R.id.btnCamera).setOnClickListener {
            startActivity(Intent(this, CameraActivity::class.java))
        }

        findViewById<View>(R.id.btnGallery).setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }

        findViewById<View>(R.id.btnVideo).setOnClickListener {
            startActivity(Intent(this, VideoActivity::class.java))
        }

        findViewById<View>(R.id.btnMessage).setOnClickListener {
            startActivity(Intent(this, MessageActivity::class.java))
        }

        findViewById<View>(R.id.btnToast).setOnClickListener {
            Toast.makeText(this, "¡Bienvenido a la App Multifuncional! 🚀", Toast.LENGTH_LONG).show()
        }
    }
}