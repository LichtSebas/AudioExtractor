package gui;

import javax.swing.*;
import java.awt.*;

public class StyleManager {

    // Colores
    public static final Color BACKGROUND = new Color(34, 34, 38);
    public static final Color PANEL = new Color(40, 40, 44);
    public static final Color TEXT = new Color(220, 220, 220);
    public static final Color ACCENT = new Color(138, 43, 226);     // morado
    public static final Color ACCENT_HOVER = new Color(159, 84, 236);

    // Fuentes (usar una que soporte emojis)
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font NORMAL_FONT = new Font("Segoe UI Emoji", Font.PLAIN, 13);

    public static void applyWindowStyle(JFrame frame) {
        frame.getContentPane().setBackground(BACKGROUND);
        frame.setFont(NORMAL_FONT);
    }

    public static JTextField styledTextField() {
        JTextField tf = new JTextField();
        tf.setBackground(PANEL);
        tf.setForeground(TEXT);
        tf.setCaretColor(TEXT);
        tf.setFont(NORMAL_FONT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70,70,70)),
                BorderFactory.createEmptyBorder(6,8,6,8)
        ));
        return tf;
    }

    public static JLabel styledLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(TEXT);
        lbl.setFont(NORMAL_FONT);
        return lbl;
    }
}

