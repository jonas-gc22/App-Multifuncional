# 📱 App Multifuncional

Aplicación Android desarrollada en Kotlin que permite al usuario acceder a múltiples funcionalidades del dispositivo desde una sola pantalla principal. La app integra el uso de la cámara, la galería de imágenes, la reproducción de videos desde internet y el envío de mensajes mediante Toast y Snackbar. Cada funcionalidad se presenta en un módulo independiente (Activity), accesible desde tarjetas interactivas en el menú principal. Esta aplicación cumple con los requisitos de manejo de hardware, interacción con el usuario y navegación entre actividades en Android.

## 🎯 Objetivo de la Aplicación

Permitir al usuario:

* Capturar fotos en tiempo real usando la cámara del dispositivo con CameraX.
* Explorar y visualizar imágenes desde la galería del dispositivo.
* Reproducir videos de YouTube directamente dentro de la app mediante WebView.
* Enviar mensajes personalizados mediante Toast y Snackbar.
* Navegar entre funcionalidades desde un menú principal con diseño Material Design.

## ⚙️ Tecnologías Utilizadas

* Kotlin
* Android Studio
* XML para diseño de interfaces
* CameraX (androidx.camera)
* MediaStore API
* WebView
* ActivityResultContracts
* Toast
* Snackbar
* MaterialCardView
* Intent
* ProcessCameraProvider

## 🧩 Componentes Utilizados

La aplicación está dividida en cinco módulos funcionales, cada uno con su propia Activity:

### 📷 CameraActivity

Permite al usuario previsualizar la cámara en tiempo real y capturar fotos. Utiliza la API de CameraX para gestionar la cámara y guarda las imágenes en la galería pública del dispositivo mediante MediaStore (compatible con API 29+). Al capturar una foto, muestra un Snackbar con la opción de ir directamente a la Galería.

### 🖼️ GalleryActivity

Permite al usuario abrir el selector de imágenes del sistema y visualizar una imagen seleccionada dentro de la app. También puede recibir una foto directamente desde CameraActivity mediante un Intent con el URI de la imagen.

### 🎬 VideoActivity

Reproduce videos de YouTube dentro de la aplicación usando un WebView configurado con JavaScript habilitado. El usuario puede cargar y recargar el video con un botón. El WebView gestiona correctamente los ciclos de vida de pausa y reanudación.

### 💬 MessageActivity

Permite al usuario escribir un mensaje personalizado y mostrarlo mediante Toast o Snackbar. Si el campo de texto está vacío, muestra un aviso indicando que debe ingresar un mensaje.

### 🔔 Toast de Bienvenida (MainActivity)

Desde la pantalla principal, el usuario puede presionar una tarjeta especial para ver un Toast de bienvenida con el mensaje: _"¡Bienvenido a la App Multifuncional! 🚀"_

## 🧠 Funcionalidades Implementadas

### 1️⃣ Captura de fotos (CameraX)

El usuario visualiza la cámara trasera en tiempo real mediante un PreviewView. Al presionar el botón de captura, la foto se guarda en la galería del dispositivo y aparece una miniatura junto a un Snackbar con la opción de abrirla en Galería.

### 2️⃣ Galería de imágenes (ActivityResultContracts)

El usuario puede seleccionar cualquier imagen del dispositivo. La imagen seleccionada se muestra de inmediato dentro de la app. Ejemplo:
`"Imagen cargada"` / `"📸 Foto desde cámara cargada"`

### 3️⃣ Reproductor de video (WebView + YouTube)

El usuario puede cargar y reproducir un video de YouTube dentro de la aplicación. El botón cambia su texto de _"▶ Cargar Video"_ a _"🔄 Recargar Video"_ tras la primera carga. Ejemplo:
`"Cargando video..."` / `"Video recargado"`

### 4️⃣ Mensajes personalizados (Toast y Snackbar)

El usuario escribe un mensaje en un campo de texto y elige si mostrarlo como Toast o Snackbar. El Snackbar incluye un botón de acción _"OK"_ para descartarlo.

### 5️⃣ Navegación entre Activities (Intent)

La pantalla principal utiliza MaterialCardView como botones de navegación. Cada tarjeta lanza su Activity correspondiente mediante un Intent explícito.

## 🎨 Diseño de Interfaz

La aplicación utiliza:

* LinearLayout con orientación vertical como contenedor principal
* MaterialCardView para cada opción del menú principal
* ScrollView para permitir desplazamiento vertical en el menú
* Header con fondo de color primario, título y subtítulo en texto blanco
* PreviewView para la visualización de la cámara en tiempo real
* ImageView para mostrar fotos capturadas o imágenes de galería
* WebView para la reproducción de video

Esto permite una interfaz:
* Moderna
* Clara
* Intuitiva

## 📁 Estructura del Proyecto

```text
app
├── java/com/example/multifuncional
│   ├── MainActivity.kt
│   ├── CameraActivity.kt
│   ├── GalleryActivity.kt
│   ├── VideoActivity.kt
│   └── MessageActivity.kt
│
├── res
│   ├── layout
│   │   ├── activity_main.xml
│   │   ├── activity_camera.xml
│   │   ├── activity_gallery.xml
│   │   ├── activity_video.xml
│   │   └── activity_message.xml
│   │
│   └── values
│       └── strings.xml
│
└── gradle
    ├── build.gradle
    ├── build.gradle.kts
    └── settings.gradle.kts
```

## 👨‍💻 Desarrolladores

* Jonás García Corniel – 1-18-4259
* Adonis Rodríguez – 117-4399
* Euris Joel Acosta – 1-19-3584
* Gabriel Hernández Galván – 2-21-3988
* Erik Miguel Gil Cruz – 1-22-5249

## 🚀 Cómo Ejecutar el Proyecto

1. Clonar el repositorio

```bash
git clone https://github.com/jonas-gc22/App-Multifuncional.git
```

2. Abrir Android Studio
3. Seleccionar Open Project
4. Buscar la carpeta del proyecto clonado
5. Esperar la sincronización de Gradle
6. Ejecutar la aplicación en:

* Un emulador de Android
* O un dispositivo físico

## 📌 Conclusión

La aplicación App Multifuncional cumple con los requisitos de desarrollo Android al implementar: • Captura de fotos con CameraX y guardado mediante MediaStore • Visualización de imágenes desde la galería del dispositivo • Reproducción de videos de YouTube mediante WebView • Mensajes interactivos con Toast y Snackbar • Navegación entre Activities con Intent • Interfaz moderna con MaterialCardView y Material Design

Esta app demuestra el uso de componentes fundamentales de Android para el acceso a hardware del dispositivo, la interacción con el usuario y la integración de contenido multimedia externo, proporcionando una base sólida para futuras mejoras como almacenamiento en la nube, autenticación de usuarios o integración con APIs externas.
