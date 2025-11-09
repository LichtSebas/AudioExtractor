import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;

public class AudioExtractor extends JFrame {

    private JTextField videoPathField;
    private JTextField outputPathField;
    private JButton selectVideoButton;
    private JButton selectOutputButton;
    private JButton extractButton;

    // Ruta a tu ejecutable de FFmpeg
    private final String ffmpegPath = "D:/FFmpeg/ffmpeg-8.0-essentials_build/bin/ffmpeg.exe";

    public AudioExtractor() {
        setTitle("Extractor de Audio de Video 🎵");
        setSize(500, 250);
        setLayout(new GridLayout(5, 1, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel para seleccionar video
        JPanel videoPanel = new JPanel(new BorderLayout());
        videoPathField = new JTextField();
        selectVideoButton = new JButton("Seleccionar Video");
        selectVideoButton.addActionListener(this::selectVideoFile);
        videoPanel.add(videoPathField, BorderLayout.CENTER);
        videoPanel.add(selectVideoButton, BorderLayout.EAST);

        // Panel para seleccionar salida
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPathField = new JTextField();
        selectOutputButton = new JButton("Guardar en...");
        selectOutputButton.addActionListener(this::selectOutputFolder);
        outputPanel.add(outputPathField, BorderLayout.CENTER);
        outputPanel.add(selectOutputButton, BorderLayout.EAST);

        // Botón para extraer audio
        extractButton = new JButton("Extraer Audio");
        extractButton.addActionListener(this::extractAudio);

        // Agregar componentes a la ventana
        add(new JLabel("Selecciona el video:"));
        add(videoPanel);
        add(new JLabel("Selecciona la carpeta de salida:"));
        add(outputPanel);
        add(extractButton);

        setVisible(true);
    }

    private void selectVideoFile(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar archivo de video");
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos de video", "mp4", "avi", "mkv", "mov"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            videoPathField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void selectOutputFolder(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar carpeta de salida");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            outputPathField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void extractAudio(ActionEvent e) {
        String videoPath = videoPathField.getText();
        String outputFolder = outputPathField.getText();

        if (videoPath.isEmpty() || outputFolder.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor selecciona el video y la carpeta de salida.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        File videoFile = new File(videoPath);
        String baseName = videoFile.getName().replaceAll("\\.[^.]+$", "");
        File outputAudioFile = new File(outputFolder, baseName + "_audio.mp3");

        // ✅ Verificar si el archivo de audio ya existe
        if (outputAudioFile.exists()) {
            int opcion = JOptionPane.showOptionDialog(
                    this,
                    "El archivo \"" + outputAudioFile.getName() + "\" ya existe.\n¿Qué deseas hacer?",
                    "Archivo existente",
                    JOptionPane.YES_NO_CANCEL_OPTION,
                    JOptionPane.WARNING_MESSAGE,
                    null,
                    new Object[]{"Reemplazar", "Cambiar nombre", "Cancelar"},
                    "Cancelar"
            );

            if (opcion == 0) {
                // Reemplazar → continuar sin cambios
            } else if (opcion == 1) {
                // Cambiar nombre → pedir nuevo nombre
                String nuevoNombre = JOptionPane.showInputDialog(this, "Ingresa un nuevo nombre para el audio:", baseName + "_nuevo");
                if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Operación cancelada.");
                    return;
                }
                outputAudioFile = new File(outputFolder, nuevoNombre + ".mp3");

                // Si el nuevo nombre también existe, volver a preguntar
                if (outputAudioFile.exists()) {
                    JOptionPane.showMessageDialog(this, "Ya existe un archivo con ese nombre. Usa otro.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                // Cancelar
                JOptionPane.showMessageDialog(this, "Operación cancelada.");
                return;
            }
        }

        try {
            // Ejecutar FFmpeg para extraer el audio
            ProcessBuilder pb = new ProcessBuilder(
                    ffmpegPath,
                    "-i", videoPath,
                    "-q:a", "0",
                    "-map", "a",
                    outputAudioFile.getAbsolutePath()
            );

            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();

            JOptionPane.showMessageDialog(this, "✅ Audio extraído correctamente:\n" + outputAudioFile.getAbsolutePath(), "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException | InterruptedException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ocurrió un error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AudioExtractor::new);
    }
}
