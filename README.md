# 🎵 AudioExtractor

**AudioExtractor** es una aplicación en Java que permite extraer el audio de cualquier video de manera sencilla y rápida. Ideal para convertir tus videos a archivos `.mp3` sin complicaciones.

---

## 📌 Características

- Interfaz **moderna y amigable** (modo oscuro con botones personalizados).
- Compatible con archivos de video: `.mp4`, `.avi`, `.mkv`.
- Permite seleccionar la carpeta de salida y personalizar el nombre del audio.
- Detecta si el archivo de audio ya existe y pregunta si deseas sobrescribirlo o guardar con un nombre diferente.
- Integración con **FFmpeg** incorporada (no necesitas instalar nada adicional si lo empaquetas junto al `.exe`).
- Disponible como **.exe** listo para Windows.

---

## 🛠 Instalación

1. Descarga el archivo `.zip` del proyecto o el `.exe` desde el repositorio.
2. Si descargaste el `.zip`, descomprime la carpeta en tu computadora.
3. Dentro de la carpeta, asegúrate de que exista la carpeta `ffmpeg` con `ffmpeg.exe`.
4. Ejecuta `AudioExtractor.exe`.

> Nota: No necesitas tener Java instalado si usas la versión `.exe` empaquetada con JRE.

---

## 🚀 Uso

1. Abre **AudioExtractor.exe**.
2. Haz clic en **“Seleccionar Video”** y elige el video que quieres convertir.
3. Haz clic en **“Guardar en…”** para seleccionar la carpeta de destino.
4. Haz clic en **“Extraer Audio”**.
5. Si el archivo ya existe, el programa te permitirá **sobrescribirlo o guardar con un nombre nuevo**.
6. ¡Listo! El audio se guardará en la carpeta seleccionada.

---

## 📂 Estructura del Proyecto
AudioExtractor/
│
├─ src/
│ ├─ gui/ # Archivos de interfaz gráfica (MainFrame.java)
│ └─ logic/ # Lógica de extracción de audio (AudioExtractorLogic.java)
│
├─ dist/ # Archivos compilados y .exe final
│ └─ ffmpeg/ # ffmpeg.exe para extracción de audio
│
└─ README.md # Documentación del proyecto

---

## 💻 Requisitos

- Windows 10 o superior
- Java 25 (si ejecutas el `.jar` directamente, no el `.exe`)
- FFmpeg incluido (para la versión `.exe` ya viene incorporado)

---

## 🎨 Personalización

- Modo oscuro y botones con emojis 🎵 para una experiencia moderna y divertida.
- Se puede cambiar el ícono del programa fácilmente desde Launch4j.

---

## 📝 Autor

**Sebastián "Licht" Gonzales Aroni**  
Email: sebastiangairthon@gmail.com

---

## 📌 Licencia

MIT License – Libre de usar y modificar.  
