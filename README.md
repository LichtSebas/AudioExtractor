# 🎵 AudioExtractor Pro

**AudioExtractor Pro** es una aplicación de escritorio moderna y rápida desarrollada en Java que permite extraer el audio de cualquier video en cuestión de segundos con la mejor calidad.

---

## 📌 Características Principales

- 🎨 **Diseño Moderno Dark Mode 2.0**: Interfaz visual estilizada con tarjetas flotantes, bordes suaves y gradientes interactivos.
- 🎬 **Zona Drag & Drop (Arrastrar y Soltar)**: Arrastra directamente tus archivos de video (`.mp4`, `.mkv`, `.avi`, `.mov`, `.webm`) a la aplicación.
- 🎛️ **Múltiples Formatos de Salida**: Exportación disponible en **MP3**, **WAV**, **AAC**, **M4A** y **FLAC**.
- 🎚️ **Selección de Calidad / Bitrate**: Elige entre **320 kbps** (Máxima calidad), **192 kbps** (Alta calidad) o **128 kbps** (Estándar).
- ⚙️ **Detección de Archivos Existentes**: Evita sobrescribir archivos accidentalmente permitiendo cambiar de nombre o reemplazar en un clic.
- ⚡ **Integración Nativa con FFmpeg**: Procesamiento multihilo rápido y sin bloqueos de interfaz.
- 📦 **Listo para Usar (Portátil)**: Descarga el ejecutable `.exe` desde Releases listo para Windows sin necesidad de instalar nada adicional.

---

## 📥 Descarga e Instalación

1. Ve a la sección de **[Releases](../../releases)** de este repositorio en GitHub.
2. Descarga la versión más reciente del archivo zip o ejecutable (`AudioExtractor-v2.0.zip` / `AudioExtractor.exe`).
3. Descomprime la carpeta en tu computadora.
4. Haz doble clic sobre **`AudioExtractor.exe`** para iniciar el programa.

> 💡 **Nota:** No necesitas tener Java instalado en tu computadora si utilizas la versión `.exe` empaquetada con JRE.

---

## 🚀 Guía de Uso

1. Abre **AudioExtractor.exe**.
2. **Arrastra tu archivo de video** a la zona central o haz clic para buscarlo.
3. Selecciona el **formato de audio** deseado (MP3, WAV, AAC, M4A, FLAC) y la **calidad / bitrate**.
4. Elige la carpeta donde deseas guardar el archivo extraído.
5. Haz clic en **“Extraer Audio Ahora”**.
6. ¡Listo! Al finalizar la extracción recibirás una notificación de éxito.

---

## 📂 Estructura del Proyecto

```text
AudioExtractor2/
│
├─ src/
│  ├─ App.java                # Punto de entrada de la aplicación
│  ├─ gui/
│  │  ├─ MainFrame.java       # Ventana principal y flujo de interfaz
│  │  ├─ DragAndDropPanel.java# Componente interactivo para arrastrar videos
│  │  ├─ StyleManager.java    # Gestor de temas, paleta de colores y estilos
│  │  ├─ GradientButton.java  # Botón primario de héroe con gradiente
│  │  └─ CustomButton.java    # Botones secundarios estilizados
│  │
│  └─ logic/
│     └─ AudioExtractorLogic.java # Integración y comandos de FFmpeg
│
└─ README.md                  # Documentación del proyecto
```

---

## 💻 Requisitos para Desarrolladores

Si deseas compilar o modificar el código fuente:

- **Windows 10 / 11**
- **JDK 17+** (o JDK 25)
- **FFmpeg.exe** ubicado en la carpeta `dist/ffmpeg/` o configurado en la variable de entorno `PATH` de tu sistema.

---

## 📝 Autor

**Sebastián "Licht" Gonzales Aroni**  
Email: `sebastiangairthon@gmail.com`

---

## 📌 Licencia

MIT License — Libre de usar, modificar y distribuir.

