package gui;

import logic.AudioExtractorLogic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

/**
 * Ventana principal modernizada de AudioExtractor Pro.
 */
public class MainFrame extends JFrame {

    private DragAndDropPanel dragAndDropPanel;
    private JTextField videoPathField;
    private JTextField outputPathField;
    private JComboBox<String> formatCombo;
    private JComboBox<String> qualityCombo;
    private GradientButton extractButton;
    private CustomButton selectOutputButton;
    private JProgressBar progressBar;
    private JLabel statusLabel;

    private final String ffmpegPath = new File("ffmpeg/ffmpeg.exe").getAbsolutePath();

    public MainFrame() {
        setTitle("🎵 AudioExtractor Pro — Licht");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 560);
        setMinimumSize(new Dimension(600, 520));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        StyleManager.applyWindowStyle(this);
        initUI();

        setVisible(true);
    }

    private void initUI() {
        JPanel contentContainer = new JPanel();
        contentContainer.setLayout(new BoxLayout(contentContainer, BoxLayout.Y_AXIS));
        contentContainer.setOpaque(false);
        contentContainer.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // --- 1. HEADER SECTION ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));

        JLabel titleLabel = new JLabel("AudioExtractor Pro");
        titleLabel.setFont(StyleManager.TITLE_FONT);
        titleLabel.setForeground(StyleManager.TEXT_PRIMARY);

        JLabel subtitleLabel = new JLabel("Extrae audio de alta calidad desde cualquier video en segundos");
        subtitleLabel.setFont(StyleManager.SUBTITLE_FONT);
        subtitleLabel.setForeground(StyleManager.TEXT_MUTED);

        JPanel textGroup = new JPanel();
        textGroup.setLayout(new BoxLayout(textGroup, BoxLayout.Y_AXIS));
        textGroup.setOpaque(false);
        textGroup.add(titleLabel);
        textGroup.add(Box.createVerticalStrut(4));
        textGroup.add(subtitleLabel);

        headerPanel.add(textGroup, BorderLayout.WEST);
        contentContainer.add(headerPanel);

        // --- 2. DRAG AND DROP CARD ---
        JPanel dragCard = StyleManager.createCardPanel();
        dragCard.setLayout(new BorderLayout());
        dragCard.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        dragAndDropPanel = new DragAndDropPanel(this::onVideoSelected);
        dragAndDropPanel.setPreferredSize(new Dimension(0, 100));
        dragCard.add(dragAndDropPanel, BorderLayout.CENTER);

        // Campo ocultable / de respaldo para la ruta del video
        JPanel pathRow = new JPanel(new BorderLayout(8, 0));
        pathRow.setOpaque(false);
        pathRow.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        videoPathField = StyleManager.styledTextField("Ruta del archivo de video...");
        videoPathField.setEditable(false);

        pathRow.add(videoPathField, BorderLayout.CENTER);
        dragCard.add(pathRow, BorderLayout.SOUTH);

        contentContainer.add(dragCard);
        contentContainer.add(Box.createVerticalStrut(14));

        // --- 3. OPTIONS & OUTPUT CARD ---
        JPanel optionsCard = StyleManager.createCardPanel();
        optionsCard.setLayout(new GridBagLayout());
        optionsCard.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fila 1: Formato y Calidad
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        optionsCard.add(StyleManager.styledLabel("Formato:"), gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.7;
        String[] formats = {"MP3 (.mp3)", "WAV (.wav)", "AAC (.aac)", "M4A (.m4a)", "FLAC (.flac)"};
        formatCombo = StyleManager.styledComboBox(formats);
        formatCombo.addActionListener(this::updateOutputExtension);
        optionsCard.add(formatCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        optionsCard.add(StyleManager.styledLabel("Calidad:"), gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.7;
        String[] qualities = {"320 kbps — Máxima calidad", "192 kbps — Alta calidad", "128 kbps — Estándar"};
        qualityCombo = StyleManager.styledComboBox(qualities);
        optionsCard.add(qualityCombo, gbc);

        // Fila 2: Guardar como
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        optionsCard.add(StyleManager.styledLabel("Guardar en:"), gbc);

        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.7;
        JPanel outputBox = new JPanel(new BorderLayout(8, 0));
        outputBox.setOpaque(false);

        outputPathField = StyleManager.styledTextField("Ruta de destino del audio...");
        selectOutputButton = new CustomButton("Destino", 110, 36);
        selectOutputButton.addActionListener(this::selectOutputFolder);

        outputBox.add(outputPathField, BorderLayout.CENTER);
        outputBox.add(selectOutputButton, BorderLayout.EAST);
        optionsCard.add(outputBox, gbc);

        contentContainer.add(optionsCard);
        contentContainer.add(Box.createVerticalStrut(16));

        // --- 4. ACTION & PROGRESS SECTION ---
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS));
        actionPanel.setOpaque(false);

        extractButton = new GradientButton("Extraer Audio Ahora", 280, 46);
        extractButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        extractButton.addActionListener(this::extractAudio);

        progressBar = new JProgressBar();
        progressBar.setIndeterminate(false);
        progressBar.setVisible(false);
        progressBar.setMaximumSize(new Dimension(380, 8));
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        progressBar.setBackground(StyleManager.INPUT_BG);
        progressBar.setForeground(StyleManager.GRADIENT_START);
        progressBar.setBorder(BorderFactory.createEmptyBorder());

        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        statusLabel.setFont(StyleManager.SMALL_FONT);
        statusLabel.setForeground(StyleManager.TEXT_MUTED);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        actionPanel.add(extractButton);
        actionPanel.add(Box.createVerticalStrut(10));
        actionPanel.add(progressBar);
        actionPanel.add(Box.createVerticalStrut(4));
        actionPanel.add(statusLabel);

        contentContainer.add(actionPanel);

        add(contentContainer, BorderLayout.CENTER);
    }

    private void onVideoSelected(File file) {
        if (file == null) return;
        videoPathField.setText(file.getAbsolutePath());
        dragAndDropPanel.setFileNameDisplay(file.getName());

        // Generar nombre automático de salida en el mismo directorio si no hay uno
        String ext = getSelectedExtension();
        String baseName = file.getName().replaceAll("\\.[^.]+$", "");
        File parentDir = file.getParentFile();
        File defaultOut = new File(parentDir, baseName + ext);
        outputPathField.setText(defaultOut.getAbsolutePath());

        statusLabel.setText("Video cargado correctamente. Listo para extraer.");
        statusLabel.setForeground(StyleManager.TEXT_MUTED);
    }

    private String getSelectedExtension() {
        int idx = formatCombo.getSelectedIndex();
        switch (idx) {
            case 1: return ".wav";
            case 2: return ".aac";
            case 3: return ".m4a";
            case 4: return ".flac";
            default: return ".mp3";
        }
    }

    private String getSelectedBitrate() {
        int idx = qualityCombo.getSelectedIndex();
        switch (idx) {
            case 1: return "192k";
            case 2: return "128k";
            default: return "320k";
        }
    }

    private void updateOutputExtension(ActionEvent e) {
        String currentOutput = outputPathField.getText().trim();
        if (!currentOutput.isEmpty()) {
            String newExt = getSelectedExtension();
            String updated = currentOutput.replaceAll("\\.[^.]+$", "") + newExt;
            outputPathField.setText(updated);
        }
    }

    private void selectOutputFolder(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar audio como...");
        String ext = getSelectedExtension();
        chooser.setSelectedFile(new File("audio_extraido" + ext));

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            outputPathField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void extractAudio(ActionEvent e) {
        String videoPath = videoPathField.getText().trim();
        String outputPath = outputPathField.getText().trim();

        if (videoPath.isEmpty() || outputPath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Por favor arrastra un video o selecciona el destino.", "Datos incompletos", JOptionPane.WARNING_MESSAGE);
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
                String newExt = getSelectedExtension();
                String nuevo = JOptionPane.showInputDialog(this, "Ingresa nuevo nombre:", base + "_nuevo");
                if (nuevo == null || nuevo.trim().isEmpty()) {
                    return;
                }
                outFile = new File(outFile.getParent(), nuevo + newExt);
                outputPathField.setText(outFile.getAbsolutePath());
                if (outFile.exists()) {
                    JOptionPane.showMessageDialog(this, "Ya existe un archivo con ese nombre.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        }

        // Ejecutar extracción en hilo secundario
        final String inputPath = videoPath;
        final File outputFileFinal = outFile;
        final String bitrate = getSelectedBitrate();

        extractButton.setEnabled(false);
        selectOutputButton.setEnabled(false);
        progressBar.setVisible(true);
        progressBar.setIndeterminate(true);
        statusLabel.setText("⏳ Procesando extracción de audio...");
        statusLabel.setForeground(StyleManager.GRADIENT_START);

        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            private Exception exc = null;

            @Override
            protected Void doInBackground() {
                try {
                    AudioExtractorLogic logic = new AudioExtractorLogic(ffmpegPath);
                    logic.extractAudio(inputPath, outputFileFinal.getAbsolutePath(), bitrate);
                } catch (Exception ex) {
                    exc = ex;
                }
                return null;
            }

            @Override
            protected void done() {
                progressBar.setVisible(false);
                progressBar.setIndeterminate(false);
                extractButton.setEnabled(true);
                selectOutputButton.setEnabled(true);

                if (exc == null) {
                    statusLabel.setText("✅ ¡Audio extraído con éxito!");
                    statusLabel.setForeground(new Color(16, 185, 129));
                    JOptionPane.showMessageDialog(MainFrame.this,
                            "✅ Audio extraído correctamente:\n" + outputFileFinal.getAbsolutePath(),
                            "Proceso completado",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    statusLabel.setText("❌ Error durante la extracción");
                    statusLabel.setForeground(new Color(239, 68, 68));
                    exc.printStackTrace();
                    JOptionPane.showMessageDialog(MainFrame.this,
                            "❌ Ocurrió un error:\n" + exc.getMessage(),
                            "Error de FFmpeg",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        };

        worker.execute();
    }
}

