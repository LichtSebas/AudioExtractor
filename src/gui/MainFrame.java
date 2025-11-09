package gui;

import logic.AudioExtractorLogic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

/**
 * Ventana principal. Usa emojis en los botones.
 */
public class MainFrame extends JFrame {

    private JTextField videoPathField;
    private JTextField outputPathField;
    private CustomButton selectVideoButton;
    private CustomButton selectOutputButton;
    private CustomButton extractButton;

    // Ajusta si no tienes ffmpeg en PATH: ruta completa, p. ej. "D:/FFmpeg/..."
    private final String defaultFfmpegPath = "D:/FFmpeg/ffmpeg-8.0-essentials_build/bin/ffmpeg.exe";

    public MainFrame() {
        setTitle("🎵 AudioExtractor — Licht");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        StyleManager.applyWindowStyle(this);

        initUI();

        setVisible(true);
    }

    private void initUI() {
        JPanel main = new JPanel(new BorderLayout());
        main.setOpaque(false);
        main.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));

        // Header
        JLabel header = new JLabel("Extraer audio desde video");
        header.setForeground(StyleManager.TEXT);
        header.setFont(StyleManager.HEADER_FONT);
        header.setBorder(BorderFactory.createEmptyBorder(0,0,12,0));
        main.add(header, BorderLayout.NORTH);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Video label + field + button
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        form.add(StyleManager.styledLabel("🎥 Video:"), gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        videoPathField = StyleManager.styledTextField();
        form.add(videoPathField, gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 1;
        selectVideoButton = new CustomButton("🔎 Seleccionar", 140, 36);
        selectVideoButton.addActionListener(this::selectVideoFile);
        form.add(selectVideoButton, gbc);

        // Output label + field + button
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        form.add(StyleManager.styledLabel("📁 Guardar como:"), gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        outputPathField = StyleManager.styledTextField();
        form.add(outputPathField, gbc);

        gbc.gridx = 1; gbc.gridy = 3; gbc.gridwidth = 1;
        selectOutputButton = new CustomButton("💾 Elegir destino", 140, 36);
        selectOutputButton.addActionListener(this::selectOutputFolder);
        form.add(selectOutputButton, gbc);

        // Extract button centered
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        extractButton = new CustomButton("🎧 Extraer Audio", 220, 44);
        extractButton.addActionListener(this::extractAudio);
        form.add(extractButton, gbc);

        main.add(form, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);
    }

    private void selectVideoFile(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar archivo de video");
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos de video", "mp4","avi","mkv","mov"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            videoPathField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void selectOutputFolder(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar audio como...");
        chooser.setSelectedFile(new File("audio_extraido.mp3"));
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            outputPathField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void extractAudio(ActionEvent e) {
        String videoPath = videoPathField.getText().trim();
        String outputPath = outputPathField.getText().trim();

        if (videoPath.isEmpty() || outputPath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Por favor selecciona un video y dónde guardar el audio.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        File outFile = new File(outputPath);
        if (outFile.exists()) {
            String[] options = {"Reemplazar", "Cambiar nombre", "Cancelar"};
            int opt = JOptionPane.showOptionDialog(this,
                    "El archivo ya existe:\n" + outFile.getName() + "\n¿Qué deseas hacer?",
                    "Archivo existente",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.WARNING_MESSAGE,
                    null, options, options[2]);

            if (opt == 2 || opt == JOptionPane.CLOSED_OPTION) return;
            if (opt == 1) { // cambiar nombre
                String base = outFile.getName().replaceAll("\\.[^.]+$", "");
                String nuevo = JOptionPane.showInputDialog(this, "Ingresa nuevo nombre:", base + "_nuevo");
                if (nuevo == null || nuevo.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Operación cancelada.", "Cancelado", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                outFile = new File(outFile.getParent(), nuevo + ".mp3");
                if (outFile.exists()) {
                    JOptionPane.showMessageDialog(this, "Ya existe un archivo con ese nombre. Intenta otro.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            // si opt == 0, reemplazar -> continuar
        }

        // Ejecutar en background con SwingWorker
        final String inputPath = videoPath;          // videoPath es la variable local actual
        final File outputFileFinal = outFile;       // outFile es la variable local actual

        extractButton.setEnabled(false);
        JDialog progress = createProgressDialog("Extrayendo audio, espera...");

        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            private Exception exc = null;

            @Override
            protected Void doInBackground() {
                try {
                    AudioExtractorLogic logic = new AudioExtractorLogic(defaultFfmpegPath);
                    logic.extractAudio(inputPath, outputFileFinal.getAbsolutePath());
                } catch (Exception ex) {
                    exc = ex;
                }
                return null;
            }

            @Override
            protected void done() {
                progress.dispose();
                extractButton.setEnabled(true);
                if (exc == null) {
                    JOptionPane.showMessageDialog(MainFrame.this, "✅ Audio extraído correctamente:\n" + outputFileFinal.getAbsolutePath(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    exc.printStackTrace();
                    JOptionPane.showMessageDialog(MainFrame.this, "❌ Ocurrió un error:\n" + exc.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        };

        worker.execute();
        progress.setVisible(true);
    }

    private JDialog createProgressDialog(String message) {
        JDialog dlg = new JDialog(this, "Procesando...", true);
        dlg.setUndecorated(true);
        JPanel p = new JPanel();
        p.setBackground(StyleManager.PANEL);
        p.setBorder(BorderFactory.createLineBorder(new Color(80,80,80)));
        p.add(new JLabel(message));
        dlg.getContentPane().add(p);
        dlg.pack();
        dlg.setLocationRelativeTo(this);
        return dlg;
    }
}
