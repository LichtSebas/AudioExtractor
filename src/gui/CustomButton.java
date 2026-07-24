package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Botón secundario estilizado para la interfaz en modo oscuro.
 */
public class CustomButton extends JButton {

    private boolean isHovered = false;
    private boolean isPressed = false;
    private final int cornerRadius = 10;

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
        setForeground(StyleManager.TEXT_PRIMARY);
        setFont(StyleManager.NORMAL_FONT);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (isEnabled()) {
                    isHovered = true;
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (isEnabled()) {
                    isPressed = true;
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                isPressed = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        Color bg = isHovered ? new Color(58, 65, 92) : StyleManager.CARD_BORDER;
        if (isPressed) {
            bg = bg.darker();
        }

        g2.setColor(bg);
        g2.fillRoundRect(0, 0, w - 1, h - 1, cornerRadius, cornerRadius);

        g2.setColor(isHovered ? StyleManager.FOCUS_BORDER : new Color(75, 85, 115));
        g2.drawRoundRect(0, 0, w - 1, h - 1, cornerRadius, cornerRadius);

        // Dibujar Texto Centrado
        g2.setFont(getFont());
        g2.setColor(isEnabled() ? StyleManager.TEXT_PRIMARY : StyleManager.TEXT_MUTED);
        FontMetrics fm = g2.getFontMetrics();
        String txt = getText() != null ? getText() : "";
        int textX = (w - fm.stringWidth(txt)) / 2;
        int textY = (h + fm.getAscent() - fm.getDescent()) / 2;
        g2.drawString(txt, textX, textY);

        g2.dispose();
    }
}


