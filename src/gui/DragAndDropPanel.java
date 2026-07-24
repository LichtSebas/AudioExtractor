package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.List;

/**
 * Panel interactivo con borde punteado para arrastrar y soltar archivos de video.
 */
public class DragAndDropPanel extends JPanel {

    private boolean isDragOver = false;
    private boolean isFileLoaded = false;
    private FileSelectedListener listener;
    private final JLabel labelText;
    private final JLabel labelSubtext;

    public interface FileSelectedListener {
        void onFileSelected(File file);
    }

    public DragAndDropPanel(FileSelectedListener listener) {
        this.listener = listener;
        setOpaque(false);
        setLayout(new GridBagLayout());
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        labelText = new JLabel("Arrastra tu video aquí o haz clic para buscar", SwingConstants.CENTER);
        labelText.setFont(StyleManager.HEADER_FONT);
        labelText.setForeground(StyleManager.TEXT_PRIMARY);

        labelSubtext = new JLabel("Formatos soportados: MP4, MKV, AVI, MOV, WEBM", SwingConstants.CENTER);
        labelSubtext.setFont(StyleManager.SMALL_FONT);
        labelSubtext.setForeground(StyleManager.TEXT_MUTED);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.insets = new Insets(32, 0, 4, 0); // espacio superior reservado para el icono vectorial
        add(labelText, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 8, 0);
        add(labelSubtext, gbc);

        // Click para buscar archivo
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JFileChooser chooser = new JFileChooser();
                chooser.setDialogTitle("Seleccionar archivo de video");
                chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos de video", "mp4", "avi", "mkv", "mov", "webm"));
                if (chooser.showOpenDialog(DragAndDropPanel.this) == JFileChooser.APPROVE_OPTION) {
                    if (DragAndDropPanel.this.listener != null) {
                        DragAndDropPanel.this.listener.onFileSelected(chooser.getSelectedFile());
                    }
                }
            }
        });

        // Configurar TransferHandler para Drag & Drop
        setTransferHandler(new TransferHandler() {
            @Override
            public boolean canImport(TransferSupport support) {
                if (support.isDataFlavorSupported(DataFlavor.javaFileListFlavor)) {
                    isDragOver = true;
                    repaint();
                    return true;
                }
                return false;
            }

            @Override
            public boolean importData(TransferSupport support) {
                isDragOver = false;
                repaint();
                try {
                    Transferable t = support.getTransferable();
                    @SuppressWarnings("unchecked")
                    List<File> files = (List<File>) t.getTransferData(DataFlavor.javaFileListFlavor);
                    if (files != null && !files.isEmpty()) {
                        File file = files.get(0);
                        if (DragAndDropPanel.this.listener != null) {
                            DragAndDropPanel.this.listener.onFileSelected(file);
                        }
                        return true;
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                return false;
            }
        });
    }

    public void setFileNameDisplay(String name) {
        isFileLoaded = true;
        labelText.setText(name);
        labelSubtext.setText("Video listo para extraer audio (haz clic para cambiar)");
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        Color bg = isDragOver ? new Color(124, 58, 237, 30) : new Color(30, 34, 48, 120);
        g2.setColor(bg);
        g2.fillRoundRect(0, 0, w - 1, h - 1, 14, 14);

        // Borde punteado
        Stroke dashed = new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10.0f, new float[]{8.0f, 6.0f}, 0.0f);
        g2.setStroke(dashed);
        g2.setColor(isDragOver ? StyleManager.FOCUS_BORDER : StyleManager.CARD_BORDER);
        g2.drawRoundRect(2, 2, w - 5, h - 5, 14, 14);

        // --- DIBUJO VECTORIAL DEL ICONO ---
        int cx = w / 2;
        int cy = 20;

        if (isFileLoaded) {
            // Círculo verde con flecha / checkmark de éxito
            g2.setColor(new Color(16, 185, 129));
            g2.fillOval(cx - 12, cy - 10, 24, 24);

            g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(Color.WHITE);
            g2.drawLine(cx - 5, cy + 2, cx - 1, cy + 6);
            g2.drawLine(cx - 1, cy + 6, cx + 6, cy - 3);
        } else {
            // Icono vectorial de cámara de video / película
            g2.setStroke(new BasicStroke(2.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(isDragOver ? StyleManager.FOCUS_BORDER : StyleManager.GRADIENT_START);

            // Cuerpo de la cámara
            g2.drawRoundRect(cx - 14, cy - 8, 20, 16, 4, 4);
            // Lente de la cámara
            int[] px = {cx + 6, cx + 14, cx + 14};
            int[] py = {cy, cy - 6, cy + 6};
            g2.drawPolygon(px, py, 3);
        }

        g2.dispose();
        super.paintComponent(g);
    }
}

