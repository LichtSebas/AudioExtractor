package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Botón primario de héroe con gradiente vibrante y esquinas redondeadas.
 */
public class GradientButton extends JButton {

    private boolean isHovered = false;
    private boolean isPressed = false;
    private final int cornerRadius = 14;

    public GradientButton(String text) {
        super(text);
        init();
    }

    public GradientButton(String text, int width, int height) {
        super(text);
        Dimension dim = new Dimension(width, height);
        setPreferredSize(dim);
        setMaximumSize(dim);
        setMinimumSize(dim);
        init();
    }

    private void init() {
        setOpaque(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setFont(StyleManager.HEADER_FONT);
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

        Color startColor = isHovered ? StyleManager.GRADIENT_HOVER_START : StyleManager.GRADIENT_START;
        Color endColor = isHovered ? StyleManager.GRADIENT_HOVER_END : StyleManager.GRADIENT_END;

        if (!isEnabled()) {
            startColor = new Color(60, 64, 84);
            endColor = new Color(50, 54, 72);
        } else if (isPressed) {
            startColor = StyleManager.GRADIENT_START.darker();
            endColor = StyleManager.GRADIENT_END.darker();
        }

        // Rellenar fondo gradiente
        GradientPaint gp = new GradientPaint(0, 0, startColor, w, h, endColor);
        g2.setPaint(gp);
        g2.fillRoundRect(0, 0, w - 1, h - 1, cornerRadius, cornerRadius);

        // Borde brillante sutil si está habilitado
        if (isEnabled() && !isPressed) {
            g2.setColor(new Color(255, 255, 255, 40));
            g2.drawRoundRect(0, 0, w - 1, h - 1, cornerRadius, cornerRadius);
        }

        // Dibujar Texto Centrado
        g2.setFont(getFont());
        g2.setColor(isEnabled() ? Color.WHITE : new Color(160, 165, 185));
        FontMetrics fm = g2.getFontMetrics();
        String txt = getText() != null ? getText() : "";
        int textX = (w - fm.stringWidth(txt)) / 2;
        int textY = (h + fm.getAscent() - fm.getDescent()) / 2;
        g2.drawString(txt, textX, textY);

        g2.dispose();
    }
}

