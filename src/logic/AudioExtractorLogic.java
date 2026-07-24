package logic;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Ejecuta FFmpeg para extraer audio con formato y calidad personalizables.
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
        extractAudio(videoPath, outputPath, "320k");
    }

    public void extractAudio(String videoPath, String outputPath, String bitrate) throws Exception {
        List<String> command = new ArrayList<>();
        command.add(ffmpegPath);
        command.add("-y");
        command.add("-i");
        command.add(videoPath);
        command.add("-vn"); // Descartar video

        String lowerOutput = outputPath.toLowerCase();

        if (lowerOutput.endsWith(".wav")) {
            command.add("-c:a");
            command.add("pcm_s16le");
        } else if (lowerOutput.endsWith(".flac")) {
            command.add("-c:a");
            command.add("flac");
        } else {
            // MP3, AAC, M4A, etc.
            command.add("-b:a");
            command.add(bitrate != null ? bitrate : "320k");
        }

        command.add(outputPath);

        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process p = pb.start();

        // Leer salida para evitar bloqueos del proceso
        try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) {
                // System.out.println("[FFmpeg] " + line);
            }
        }

        int exit = p.waitFor();
        if (exit != 0) {
            throw new RuntimeException("FFmpeg terminó con código de error: " + exit);
        }
    }
}
