package com.example.multifuncional

import android.os.Bundle
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class VideoActivity : AppCompatActivity() {

    private lateinit var videoWebView: WebView
    private var videoLoaded = false

    // ✅ Cambia el ID del video de YouTube aquí (lo que va después de watch?v=)
    private val youtubeVideoId = "zkTf0LmDqKI"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video)

        videoWebView = findViewById(R.id.videoWebView)

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        // Configurar WebView para reproducir video
        videoWebView.settings.apply {
            javaScriptEnabled = true
            mediaPlaybackRequiresUserGesture = false
            domStorageEnabled = true
            loadWithOverviewMode = true
            useWideViewPort = true
            pluginState = WebSettings.PluginState.ON
        }
        videoWebView.webChromeClient = WebChromeClient()

        // Botón: cargar/recargar video
        findViewById<View>(R.id.btnPlayPause).setOnClickListener {
            if (!videoLoaded) {
                loadYouTubeVideo()
                (it as? android.widget.Button)?.text = "🔄  Recargar Video"
                videoLoaded = true
                Toast.makeText(this, "Cargando video...", Toast.LENGTH_SHORT).show()
            } else {
                loadYouTubeVideo()
                Toast.makeText(this, "Video recargado", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadYouTubeVideo() {
        // ✅ Carga YouTube directamente (evita restricción de embedding)
        videoWebView.settings.userAgentString =
            "Mozilla/5.0 (Linux; Android 12; Pixel 6) AppleWebKit/537.36 " +
                    "(KHTML, like Gecko) Chrome/112.0.0.0 Mobile Safari/537.36"

        videoWebView.loadUrl("https://www.youtube.com/watch?v=$youtubeVideoId")
    }

    override fun onPause() {
        super.onPause()
        videoWebView.onPause()
    }

    override fun onResume() {
        super.onResume()
        videoWebView.onResume()
    }

    override fun onDestroy() {
        super.onDestroy()
        videoWebView.destroy()
    }
}