package gui;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class StyleManager {

    // Paleta de Colores Dark Premium
    public static final Color BG_DARK = new Color(15, 17, 26);         // #0F111A
    public static final Color CARD_BG = new Color(24, 27, 38);         // #181B26
    public static final Color CARD_BORDER = new Color(43, 48, 68);     // #2B3044
    public static final Color INPUT_BG = new Color(30, 34, 48);        // #1E2230
    public static final Color INPUT_BORDER = new Color(50, 56, 78);    // #32384E
    public static final Color FOCUS_BORDER = new Color(124, 58, 237);  // #7C3AED
    public static final Color TEXT_PRIMARY = new Color(243, 244, 246); // #F3F4F6
    public static final Color TEXT_MUTED = new Color(156, 163, 175);   // #9CA3AF

    // Gradientes Principales
    public static final Color GRADIENT_START = new Color(124, 58, 237); // #7C3AED
    public static final Color GRADIENT_END = new Color(79, 70, 229);    // #4F46E5
    public static final Color GRADIENT_HOVER_START = new Color(139, 92, 246); // #8B5CF6
    public static final Color GRADIENT_HOVER_END = new Color(99, 102, 241);   // #6366F1

    // Fuentes
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font NORMAL_FONT = new Font("Segoe UI Emoji", Font.PLAIN, 13);
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 11);

    public static void applyWindowStyle(JFrame frame) {
        frame.getContentPane().setBackground(BG_DARK);
        frame.setFont(NORMAL_FONT);
    }

    public static JPanel createCardPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CARD_BG);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.setColor(CARD_BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        return panel;
    }

    public static JTextField styledTextField(String placeholder) {
        JTextField tf = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !isFocusOwner() && placeholder != null) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(TEXT_MUTED);
                    g2.setFont(getFont());
                    Insets insets = getInsets();
                    g2.drawString(placeholder, insets.left, getHeight() / 2 + g2.getFontMetrics().getAscent() / 2 - 2);
                    g2.dispose();
                }
            }
        };

        tf.setBackground(INPUT_BG);
        tf.setForeground(TEXT_PRIMARY);
        tf.setCaretColor(TEXT_PRIMARY);
        tf.setFont(NORMAL_FONT);

        Border normalBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(INPUT_BORDER, 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        );

        Border focusBorder = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(FOCUS_BORDER, 2, true),
                BorderFactory.createEmptyBorder(7, 11, 7, 11)
        );

        tf.setBorder(normalBorder);

        tf.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                tf.setBorder(focusBorder);
                tf.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                tf.setBorder(normalBorder);
                tf.repaint();
            }
        });

        return tf;
    }

    public static JLabel styledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(TEXT_PRIMARY);
        lbl.setFont(NORMAL_FONT);
        return lbl;
    }

    public static <T> JComboBox<T> styledComboBox(T[] items) {
        JComboBox<T> combo = new JComboBox<>(items);
        combo.setBackground(INPUT_BG);
        combo.setForeground(TEXT_PRIMARY);
        combo.setFont(NORMAL_FONT);
        combo.setFocusable(false);
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(INPUT_BORDER, 1, true),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        return combo;
    }
}


