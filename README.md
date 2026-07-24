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
- 📦 **Ejecutable `.jar` Portátil**: Ejecútalo directamente con Java en cualquier sistema.

---

## 📥 Descarga e Instalación

1. Ve a la sección de **[Releases](../../releases)** de este repositorio en GitHub.
2. Descarga la versión más reciente del archivo **`AudioExtractor.jar`** (o el paquete `.zip`).
3. Haz doble clic sobre **`AudioExtractor.jar`** o ejecútalo desde tu terminal:
   ```powershell
   java -jar AudioExtractor.jar
   ```

> 💡 **Nota:** Requiere tener **Java (JDK/JRE 17+)** instalado y que exista el ejecutable **`ffmpeg.exe`** (en la carpeta `ffmpeg/` o en las variables de entorno de tu sistema).

---

## 🚀 Guía de Uso

1. Ejecuta **`AudioExtractor.jar`**.
2. **Arrastra tu archivo de video** a la zona central o haz clic para buscarlo.
3. Selecciona el **formato de audio** deseado (MP3, WAV, AAC, M4A, FLAC) y la **calidad / bitrate**.
4. Elige la carpeta donde deseas guardar el archivo extraído.
5. Haz clic en **“Extraer Audio Ahora”**.
6. ¡Listo! Al finalizar la extracción recibirás una notificación de éxito.

---

## 🛠️ Compilación Automática (Script `build.bat`)

Si clonas el repositorio y deseas generar el archivo `.jar` actualizado tú mismo:

1. Ejecuta el script **`build.bat`** haciendo doble clic o desde PowerShell:
   ```powershell
   .\build.bat
   ```
2. El script compilará automáticamente todo el código fuente y generará el archivo ejecutable en **`dist/AudioExtractor.jar`**.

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
├─ build.bat                  # Script automático de compilación a .jar
└─ README.md                  # Documentación del proyecto
```

---

## 💻 Requisitos para Desarrolladores

- **Windows 10 / 11**
- **JDK 17+** (o JDK 25)
- **FFmpeg.exe** ubicado en `dist/ffmpeg/` o configurado en el `PATH` del sistema.

---

## 📝 Autor

**Sebastián "Licht" Gonzales Aroni**  
Email: `sebastiangairthon@gmail.com`

---

## 📌 Licencia

MIT License — Libre de usar, modificar y distribuir.


