package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Botón personalizado: morado, esquinas redondeadas, hover.
 * Texto puede incluir emojis (usa fuente Segoe UI Emoji).
 */
public class CustomButton extends JButton {

    private Color base = StyleManager.ACCENT;
    private final Color hover = StyleManager.ACCENT_HOVER;
    private final int arc = 14;

    public CustomButton(String text) {
        super(text);
        init();
    }

    public CustomButton(String text, int width, int height) {
        super(text);
        setPreferredSize(new Dimension(width, height));
        init();
    }

    private void init() {
        setOpaque(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setFont(StyleManager.NORMAL_FONT);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setMargin(new Insets(8,12,8,12));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                base = hover;
                repaint();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                base = StyleManager.ACCENT;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(base);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
        super.paintComponent(g2);
        g2.dispose();
    }

    @Override
    public void updateUI() {
        super.updateUI();
        setForeground(Color.WHITE);
    }
}
