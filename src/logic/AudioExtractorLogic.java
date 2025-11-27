    package logic;

    import java.io.BufferedReader;
    import java.io.InputStreamReader;

    /**
     * Ejecuta FFmpeg para extraer audio. Lanza excepción si falla.
     */
    public class AudioExtractorLogic {

        private final String ffmpegPath;

        /**
         * @param ffmpegPath "ffmpeg" si está en PATH o ruta completa al exe
         */
        public AudioExtractorLogic(String ffmpegPath) {
            this.ffmpegPath = ffmpegPath;
        }

        public void extractAudio(String videoPath, String outputPath) throws Exception {
            ProcessBuilder pb = new ProcessBuilder(
                    ffmpegPath,
                    "-y",          // sobrescribir si se decide
                    "-i", videoPath,
                    "-q:a", "0",
                    "-map", "a",
                    outputPath
            );
            pb.redirectErrorStream(true);
            Process p = pb.start();

            // leer salida (evita bloqueos)
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                String line;
                while ((line = br.readLine()) != null) {
                    // opcional: System.out.println("[ffmpeg] " + line);
                }
            }

            int exit = p.waitFor();
            if (exit != 0) throw new RuntimeException("FFmpeg terminó con código: " + exit);
        }
    }
